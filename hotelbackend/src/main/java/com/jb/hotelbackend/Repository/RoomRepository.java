package com.jb.hotelbackend.Repository;

import com.jb.hotelbackend.Entity.BookingStatus;
import com.jb.hotelbackend.Entity.RoomEntity;
import com.jb.hotelbackend.Entity.RoomType;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface RoomRepository extends JpaRepository<RoomEntity, Long> {

    @Query("SELECT r FROM RoomEntity r "+
            "WHERE r.roomType = :type " +
            "AND NOT EXISTS (SELECT b FROM BookingEntity b WHERE b.room = r AND b.fromDate < :toDate AND b.toDate > :fromDate " +
                        "AND b.status != :status)")
    List<RoomEntity> findAvailableRooms(@Param("type") RoomType type,
                                        @Param("fromDate") LocalDateTime fromDate,
                                        @Param("toDate") LocalDateTime toDate,
                                        @Param("status")BookingStatus cancelledStatus);

    @Lock(LockModeType.OPTIMISTIC_FORCE_INCREMENT)
    @Query("SELECT r FROM RoomEntity r WHERE r.roomNumber = :id")
    RoomEntity findByIdForBooking(@Param("id") long id);
}
