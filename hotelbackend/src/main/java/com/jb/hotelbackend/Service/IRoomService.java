package com.jb.hotelbackend.Service;

import com.jb.hotelbackend.Dto.RoomDto;
import com.jb.hotelbackend.Entity.RoomEntity;
import com.jb.hotelbackend.Entity.RoomType;

import java.time.LocalDateTime;
import java.util.List;

public interface IRoomService {
    RoomDto createRoom(RoomDto roomDto);
    RoomDto getRoomById(long id);
    RoomDto updateRoom(RoomDto roomDto, long id);
    void deleteRoom(long id);
    List<RoomDto> getAllRooms();
    RoomEntity lockRoomForBooking(long id);
    List<RoomDto> getAvailableRooms(RoomType type, LocalDateTime fromDate, LocalDateTime toDate);
    RoomEntity getRoomEntityById(long id);
}
