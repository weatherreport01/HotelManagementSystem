package com.jb.hotelbackend.Service.impl;

import com.jb.hotelbackend.Dto.CreateRoomRequest;
import com.jb.hotelbackend.Dto.RoomDto;
import com.jb.hotelbackend.Dto.UpdateRoomRequest;
import com.jb.hotelbackend.Entity.BookingStatus;
import com.jb.hotelbackend.Entity.RoomEntity;
import com.jb.hotelbackend.Entity.RoomStatus;
import com.jb.hotelbackend.Entity.RoomType;
import com.jb.hotelbackend.Repository.RoomRepository;
import com.jb.hotelbackend.Service.IRoomService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class RoomService implements IRoomService {

    private final RoomRepository ROOM_REPOSITORY;

    @Autowired
    public RoomService(RoomRepository ROOM_REPOSITORY) {
        this.ROOM_REPOSITORY = ROOM_REPOSITORY;
    }

    @Override
    public RoomDto createRoom(CreateRoomRequest roomDto) {
        RoomEntity room = new RoomEntity();
        room.setRoomNumber(roomDto.getRoomNumber());
        room.setRoomType(roomDto.getRoomType());
        room.setStatus(RoomStatus.CLEAN); // change this later
        ROOM_REPOSITORY.save(room);

        return mapToDto(room);
    }

    @Override
    public RoomDto getRoomById(long id) {
        RoomEntity room = ROOM_REPOSITORY.findById(id).orElseThrow(()->new EntityNotFoundException("Room not found"));
        return mapToDto(room);
    }

    @Override
    public RoomDto updateRoom(UpdateRoomRequest roomDto, int roomNumber) {
        RoomEntity room = ROOM_REPOSITORY.findByRoomNumber(roomNumber).orElseThrow(()->new EntityNotFoundException("Room not found"));
        room.setRoomType(roomDto.getRoomType());
        // should also allow to change room status
        RoomEntity updatedRoom = ROOM_REPOSITORY.save(room);
        return mapToDto(updatedRoom);
    }

    @Override
    public void deleteRoom(int roomNumber) {
        RoomEntity room = ROOM_REPOSITORY.findByRoomNumber(roomNumber).orElseThrow(()->new EntityNotFoundException("Room not found"));
        ROOM_REPOSITORY.delete(room);
    }

    // need to implement pagination
    @Override
    public List<RoomDto> getAllRooms() {

        List<RoomEntity> result = ROOM_REPOSITORY.findAll();
        return result.stream().map((room)-> mapToDto(room)).collect(Collectors.toList());
    }

    // should ONLY be accessed by the booking service. Do not create an endpoint to this service
    @Override
    public RoomEntity lockRoom(UUID id) {
        RoomEntity room = ROOM_REPOSITORY.findByIdForBooking(id).orElseThrow(()-> new EntityNotFoundException("Room not found"));
        ROOM_REPOSITORY.flush();
        return room;

    }

    @Override
    public List<RoomDto> getAvailableRooms(RoomType type, LocalDate fromDate, LocalDate toDate) {
        List<RoomEntity> roomList = ROOM_REPOSITORY.findAvailableRooms(type, fromDate, toDate, BookingStatus.CANCELLED).orElseThrow(()-> new EntityNotFoundException("No rooms found"));
        List<RoomDto> roomDtoList = roomList.stream().map((room)-> mapToDto(room)).collect(Collectors.toList());
        return roomDtoList;
    }

    @Override
    public RoomEntity getRoomEntityById(long id) {
        return ROOM_REPOSITORY.findById(id).orElseThrow(()-> new EntityNotFoundException("Room not found"));
    }

    @Override
    public UUID getRoomIdFromRoomNumber(int roomNumber) {
        return ROOM_REPOSITORY.findByRoomNumber(roomNumber).orElseThrow(()-> new EntityNotFoundException("Room Not found")).getRoomId();
    }

    @Override
    public RoomDto getRoomByRoomNumber(int roomNumber) {
        return mapToDto(ROOM_REPOSITORY.findByRoomNumber(roomNumber).orElseThrow(()-> new EntityNotFoundException("Room Not found")));
    }


    // Mappers
    private RoomEntity mapToEntity(RoomDto roomDto){
        RoomEntity room = new RoomEntity();
        room.setRoomId(roomDto.getRoomId());
        room.setRoomNumber(roomDto.getRoomNumber());
        room.setRoomType(roomDto.getRoomType());
        room.setStatus(roomDto.getRoomStatus());
        return room;
    }

    private RoomDto mapToDto(RoomEntity room){
        RoomDto roomDto = new RoomDto();
        roomDto.setRoomId(room.getRoomId());
        roomDto.setRoomType(room.getRoomType());
        roomDto.setRoomNumber(room.getRoomNumber());
        roomDto.setRoomStatus(room.getStatus());
        return roomDto;
    }
}
