package com.jb.hotelbackend.Repository;

import com.jb.hotelbackend.Entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface RoomRepository extends JpaRepository<Room, UUID> {

}
