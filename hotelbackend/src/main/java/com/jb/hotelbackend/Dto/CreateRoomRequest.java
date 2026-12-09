package com.jb.hotelbackend.Dto;

import com.jb.hotelbackend.Entity.RoomType;

public class CreateRoomRequest {
    private RoomType roomType;
    private int roomNumber;

    public CreateRoomRequest() {
    }

    public CreateRoomRequest(RoomType roomType,int roomNumber) {
        this.roomType = roomType;
        this.roomNumber = roomNumber;
    }

    public RoomType getRoomType() {
        return roomType;
    }

    public void setRoomType(RoomType roomType) {
        this.roomType = roomType;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(int roomNumber) {
        this.roomNumber = roomNumber;
    }
}

