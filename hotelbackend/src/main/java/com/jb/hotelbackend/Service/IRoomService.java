package com.jb.hotelbackend.Service;

import com.jb.hotelbackend.Dto.CreateRoomRequest;
import com.jb.hotelbackend.Dto.RoomDto;
import com.jb.hotelbackend.Dto.UpdateRoomRequest;
import com.jb.hotelbackend.Entity.RoomEntity;
import com.jb.hotelbackend.Entity.RoomType;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public interface IRoomService {
    RoomDto createRoom(CreateRoomRequest roomDto);
    RoomDto getRoomById(long id);
    RoomDto updateRoom(UpdateRoomRequest roomDto, int roomNumber);
    void deleteRoom(int roomNumber);
    List<RoomDto> getAllRooms();
    RoomEntity lockRoom(UUID id);
    List<RoomDto> getAvailableRooms(RoomType type, LocalDate fromDate, LocalDate toDate);
    RoomEntity getRoomEntityById(long id);
    UUID getRoomIdFromRoomNumber(int roomNumber);
    RoomDto getRoomByRoomNumber(int roomNumber);
}
