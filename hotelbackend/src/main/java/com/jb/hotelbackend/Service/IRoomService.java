package com.jb.hotelbackend.Service;

import com.jb.hotelbackend.Dto.CreateRoomRequest;
import com.jb.hotelbackend.Dto.RoomDto;
import com.jb.hotelbackend.Dto.UpdateRoomRequest;
import com.jb.hotelbackend.Entity.RoomEntity;
import com.jb.hotelbackend.Entity.RoomType;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public interface IRoomService {
    RoomDto createRoom(CreateRoomRequest roomDto);
    RoomDto getRoomById(long id);
    RoomDto updateRoom(UpdateRoomRequest roomDto, long id);
    void deleteRoom(long id);
    List<RoomDto> getAllRooms();
    RoomEntity lockRoom(long id);
    List<RoomDto> getAvailableRooms(RoomType type, LocalDate fromDate, LocalDate toDate);
    RoomEntity getRoomEntityById(long id);
}
