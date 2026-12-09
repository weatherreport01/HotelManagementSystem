package com.jb.hotelbackend.Repository;

import com.jb.hotelbackend.Entity.BookingStatus;
import com.jb.hotelbackend.Entity.RoomEntity;
import com.jb.hotelbackend.Entity.RoomType;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface RoomRepository extends JpaRepository<RoomEntity, Long> {

    @Query("SELECT r FROM RoomEntity r "+
            "WHERE r.roomType = :type " +
            "AND NOT EXISTS (SELECT b FROM BookingEntity b WHERE b.room = r AND b.fromDate < :toDate AND b.toDate > :fromDate " +
                        "AND b.status != :status)")
    Optional<List<RoomEntity>> findAvailableRooms(@Param("type") RoomType type,
                                        @Param("fromDate") LocalDate fromDate,
                                        @Param("toDate") LocalDate toDate,
                                        @Param("status")BookingStatus cancelledStatus);

    @Lock(LockModeType.OPTIMISTIC_FORCE_INCREMENT)
    @Query("SELECT r FROM RoomEntity r WHERE r.roomId = :id")
    Optional<RoomEntity> findByIdForBooking(@Param("id") UUID id);

    Optional<RoomEntity> findByRoomNumber(int roomNumber);
}
