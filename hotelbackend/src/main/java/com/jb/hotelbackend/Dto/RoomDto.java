package com.jb.hotelbackend.Dto;


import com.jb.hotelbackend.Entity.RoomStatus;
import com.jb.hotelbackend.Entity.RoomType;

import java.util.UUID;

public class RoomDto {
    private UUID roomId;
    private int roomNumber;
    private RoomType roomType;
    private RoomStatus roomStatus;

    public RoomDto(UUID roomId, int roomNumber, RoomType roomType, RoomStatus roomStatus) {
        this.roomId = roomId;
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.roomStatus = roomStatus;
    }

    public RoomDto() {
    }

    public UUID getRoomId() {
        return roomId;
    }

    public void setRoomId(UUID roomId) {
        this.roomId = roomId;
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

    public RoomStatus getRoomStatus() {
        return roomStatus;
    }

    public void setRoomStatus(RoomStatus roomStatus) {
        this.roomStatus = roomStatus;
    }

    @Override
    public String toString() {
        return "RoomDto{" +
                "roomId=" + roomId +
                ", roomNumber=" + roomNumber +
                ", roomType=" + roomType +
                ", roomStatus=" + roomStatus +
                '}';
    }
}

