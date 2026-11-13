package com.jb.hotelbackend.Repository;

import com.jb.hotelbackend.Entity.Booking;
import com.jb.hotelbackend.Entity.BookingStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public interface BookingRepository extends JpaRepository<Booking, UUID> {



    boolean existsByRoomIdAndStatusNotAndFromDateLessThanAndToDateGreaterThan(long roomId, BookingStatus status, LocalDateTime toDate, LocalDateTime fromDate);
}
