package com.jb.hotelbackend.entities;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.util.UUID;

@Entity

public class Room {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID roomId;
    private int roomNumber; // the hotel will have around 100 rooms
    private RoomType roomType;
    private RoomStatus status;
}
