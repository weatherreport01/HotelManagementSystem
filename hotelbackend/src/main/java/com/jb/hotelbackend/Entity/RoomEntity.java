package com.jb.hotelbackend.Entity;

import jakarta.persistence.*;
import java.util.Objects;

@Entity
public class RoomEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long roomNumber; // the hotel will have around 100 rooms
    @Enumerated(EnumType.STRING)
    private RoomType roomType;
    @Enumerated(EnumType.STRING)
    private RoomStatus status;
    private double pricePerNight;
    @Version
    private Long version;


    public RoomEntity(RoomType roomType, RoomStatus status, double roomPrice) {
        this.roomType = roomType;
        this.status = status;
        this.pricePerNight = roomPrice;
    }

    public RoomEntity() {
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

    public RoomStatus getStatus() {
        return status;
    }

    public void setStatus(RoomStatus status) {
        this.status = status;
    }

    public double getPricePerNight() {
        return pricePerNight;
    }

    public void setPricePerNight(double pricePerNight) {
        this.pricePerNight = pricePerNight;
    }

    @Override
    public String toString() {
        return "RoomEntity{" +
                "roomNumber=" + roomNumber +
                ", roomType=" + roomType +
                ", status=" + status +
                ", pricePerNight=" + pricePerNight +
                '}';
    }
}
