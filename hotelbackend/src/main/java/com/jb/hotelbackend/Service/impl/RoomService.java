package com.jb.hotelbackend.Service.impl;

import com.jb.hotelbackend.Dto.RoomDto;
import com.jb.hotelbackend.Entity.Room;
import com.jb.hotelbackend.Entity.RoomStatus;
import com.jb.hotelbackend.Entity.RoomType;
import com.jb.hotelbackend.Repository.RoomRepository;
import com.jb.hotelbackend.Service.IRoomService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class RoomService implements IRoomService {

    private RoomRepository roomRepository;

    @Autowired
    public RoomService(RoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    @Override
    public RoomDto createRoom(RoomDto roomDto) {
        Room room = new Room();
        room.setRoomType(roomDto.getRoomType());
        room.setStatus(RoomStatus.CLEAN); // change this later
        roomRepository.save(room);

        return mapToDto(room);
    }

    @Override
    public RoomDto getRoomById(long id) {
        Room room = roomRepository.findById(id).orElseThrow(()->new EntityNotFoundException("Room not found"));
        return mapToDto(room);
    }

    @Override
    public RoomDto updateRoom(RoomDto roomDto, long id) {
        Room room = roomRepository.findById(id).orElseThrow(()->new EntityNotFoundException("Room not found"));
        room.setRoomType(roomDto.getRoomType());
        // should also allow to change room status
        Room updatedRoom = roomRepository.save(room);
        return mapToDto(updatedRoom);
    }

    @Override
    public void deleteRoom(long id) {
        Room room = roomRepository.findById(id).orElseThrow(()->new EntityNotFoundException("Room not found"));
        roomRepository.delete(room);
    }

    // need to implement pagination
    @Override
    public List<RoomDto> getAllRooms() {
        return null;
    }

    // should ONLY be accessed by the booking service. Do not create an endpoint to this service
    @Override
    public Room lockRoomForBooking(long id) {
        Room room = roomRepository.findByIdForBooking(id);
        if (room == null){
            throw new EntityNotFoundException("Room not found");
        }
        else{
            roomRepository.flush();
            return room;
        }
    }

    @Override
    public List<RoomDto> getAvailableRooms(RoomType type, LocalDateTime fromDate, LocalDateTime toDate) {
        List<Room> roomList = roomRepository.findAvailableRooms(type, fromDate, toDate);
        List<RoomDto> roomDtoList = roomList.stream().map((room)-> mapToDto(room)).collect(Collectors.toList());
        return roomDtoList;
    }

    @Override
    public Room getRoomEntityById(long id) {
        return roomRepository.findById(id).orElseThrow(()-> new EntityNotFoundException("Room not found"));
    }


    // Mappers
    private Room mapToEntity(RoomDto roomDto){
        Room room = new Room();
        room.setRoomNumber(roomDto.getRoomNumber());
        room.setRoomType(roomDto.getRoomType());
        room.setStatus(RoomStatus.CLEAN); // should change this - temp value
        return room;
    }

    private RoomDto mapToDto(Room room){
        RoomDto roomDto = new RoomDto();
        roomDto.setRoomNumber(room.getRoomNumber());
        roomDto.setRoomType(room.getRoomType());
        return roomDto;
    }
}
