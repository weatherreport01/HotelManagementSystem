package com.jb.hotelbackend.Repository;

import com.jb.hotelbackend.Entity.BookingEntity;
import com.jb.hotelbackend.Entity.BookingStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public interface BookingRepository extends JpaRepository<BookingEntity, UUID> {

    boolean existsByRoom_RoomNumberAndStatusNotAndBookingIdNotAndFromDateLessThanAndToDateGreaterThan(
            long roomNumber,
            BookingStatus status,
            UUID bookingId,
            LocalDate toDate,
            LocalDate fromDate);
    List<BookingEntity> findAllByUser_Email(String email);
}
