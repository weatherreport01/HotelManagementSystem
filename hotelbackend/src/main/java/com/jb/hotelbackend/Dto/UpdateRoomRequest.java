package com.jb.hotelbackend.Dto;

import com.jb.hotelbackend.Entity.RoomStatus;
import com.jb.hotelbackend.Entity.RoomType;

public class UpdateRoomRequest {
    private RoomType roomType;
    private RoomStatus roomStatus;

    public UpdateRoomRequest() {
    }

    public UpdateRoomRequest(RoomType roomType, RoomStatus roomStatus) {
        this.roomType = roomType;
        this.roomStatus = roomStatus;
    }

    public RoomType getRoomType() {
        return roomType;
    }

    public void setRoomType(RoomType roomType) {
        this.roomType = roomType;
    }

    public RoomStatus getRoomStatus() {
        return roomStatus;
    }

    public void setRoomStatus(RoomStatus roomStatus) {
        this.roomStatus = roomStatus;
    }
}
