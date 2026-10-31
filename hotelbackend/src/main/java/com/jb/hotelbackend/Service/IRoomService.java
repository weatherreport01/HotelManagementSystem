package com.jb.hotelbackend.Service;

import com.jb.hotelbackend.Dto.RoomDto;

import java.util.List;

public interface IRoomService {
    RoomDto createRoom(RoomDto roomDto);
    RoomDto getRoomById(long id);
    RoomDto updateRoom(RoomDto roomDto, long id);
    void deleteRoom(long id);
    List<RoomDto> getAllRooms();
}
