package com.jb.hotelbackend.Repository;

import com.jb.hotelbackend.Entity.BookingEntity;
import com.jb.hotelbackend.Entity.BookingStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.UUID;

public interface BookingRepository extends JpaRepository<BookingEntity, UUID> {

    boolean existsByRoom_RoomNumberAndStatusNotAndFromDateLessThanAndToDateGreaterThan(long roomId, BookingStatus status, LocalDate toDate, LocalDate fromDate);
}
