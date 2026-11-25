package com.jb.hotelbackend.Dto;

import com.jb.hotelbackend.Entity.RoomType;

public class CreateRoomRequest {
    private RoomType roomType;

    public CreateRoomRequest() {
    }

    public CreateRoomRequest(RoomType roomType) {
        this.roomType = roomType;
    }

    public RoomType getRoomType() {
        return roomType;
    }

    public void setRoomType(RoomType roomType) {
        this.roomType = roomType;
    }
}

