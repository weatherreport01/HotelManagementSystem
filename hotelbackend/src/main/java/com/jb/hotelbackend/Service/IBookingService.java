package com.jb.hotelbackend.Service;

import com.jb.hotelbackend.Dto.BookingDto;
import com.jb.hotelbackend.Dto.CreateBookingRequest;
import com.jb.hotelbackend.Dto.UpdateBookingRequest;

import java.util.List;
import java.util.UUID;

public interface IBookingService {
    BookingDto createBooking(CreateBookingRequest bookingDto, String userEmail);
    BookingDto updateBooking(UpdateBookingRequest bookingDto, UUID bookingId);
    void cancelBooking(UUID bookingId);
    BookingDto getBookingById(UUID id);
    List<BookingDto> getBookingsByEmail(String email);




}
