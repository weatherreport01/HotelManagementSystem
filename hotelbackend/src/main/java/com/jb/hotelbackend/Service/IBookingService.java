package com.jb.hotelbackend.Service;

import com.jb.hotelbackend.Dto.BookingDto;

import java.util.List;
import java.util.UUID;

public interface IBookingService {
    BookingDto createBooking(BookingDto bookingDto);
    BookingDto updateBooking(BookingDto bookingDto,UUID id);
    void cancelBooking(UUID bookingId);
    BookingDto getBookingById(UUID id);
    List<BookingDto> getBookingsByName(String name);
    List<BookingDto> getBookingsByEmail(String email);



}
