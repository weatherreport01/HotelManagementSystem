package com.jb.hotelbackend.Service;

import com.jb.hotelbackend.Dto.BookingDto;

import java.util.List;
import java.util.UUID;

public interface IBookingService {
    BookingDto createBooking(BookingDto bookingDto);
    BookingDto updateBooking(BookingDto bookingDto);
    void cancelBooking(UUID bookingId);
    List<BookingDto> getBookingByName(String name);
    BookingDto getBookingByEmail(String email);



}
