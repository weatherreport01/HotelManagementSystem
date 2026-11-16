package com.jb.hotelbackend.Dto;


import com.jb.hotelbackend.Entity.RoomStatus;
import com.jb.hotelbackend.Entity.RoomType;

import java.util.Objects;

public class RoomDto {
    private long roomNumber;
    private RoomType roomType;
    private RoomStatus roomStatus;
    private double pricePerNight;

    public RoomDto(long roomNumber, RoomType roomType, double price, RoomStatus roomStatus) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.pricePerNight = price;
        this.roomStatus = roomStatus;
    }

    public RoomDto() {
    }

    public long getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(long roomNumber) {
        this.roomNumber = roomNumber;
    }

    public RoomType getRoomType() {
        return roomType;
    }

    public void setRoomType(RoomType roomType) {
        this.roomType = roomType;
    }

    public double getPricePerNight() {
        return pricePerNight;
    }

    public void setPricePerNight(double pricePerNight) {
        this.pricePerNight = pricePerNight;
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
                "roomNumber=" + roomNumber +
                ", roomType=" + roomType +
                ", pricePerNight=" + pricePerNight +
                '}';
    }
}

