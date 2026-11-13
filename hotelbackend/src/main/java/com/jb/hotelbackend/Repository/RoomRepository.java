package com.jb.hotelbackend.Repository;

import com.jb.hotelbackend.Entity.Room;
import com.jb.hotelbackend.Entity.RoomType;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface RoomRepository extends JpaRepository<Room, Long> {

    @Query("SELECT r FROM Room r "+
            "WHERE r.type = :type " +
            "AND NOT EXISTS (SELECT b FROM Booking b WHERE b.room = r AND b.fromDate < :toDate AND b.toDate > :fromDate " +
                        "AND b.status != BookingStatus.CANCELLED)")
    List<Room> findAvailableRooms(@Param("type") RoomType type,
                                  @Param("fromDate") LocalDateTime fromDate,
                                  @Param("toDate") LocalDateTime toDate);

    @Lock(LockModeType.OPTIMISTIC_FORCE_INCREMENT)
    @Query("SELECT r FROM Room r WHERE r.id = :id")
    Room findByIdForBooking(@Param("id") long id);
}
