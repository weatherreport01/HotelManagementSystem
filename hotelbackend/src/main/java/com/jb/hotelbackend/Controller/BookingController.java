package com.jb.hotelbackend.Controller;

import com.jb.hotelbackend.Dto.BookingDto;
import com.jb.hotelbackend.Dto.CreateBookingRequest;
import com.jb.hotelbackend.Dto.UpdateBookingRequest;
import com.jb.hotelbackend.Security.CustomUserDetails;
import com.jb.hotelbackend.Service.IBookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/")
public class BookingController {
    private final IBookingService BOOKING_SERVICE;

    @Autowired
    public BookingController(IBookingService BOOKING_SERVICE){
        this.BOOKING_SERVICE = BOOKING_SERVICE;
    }

    @GetMapping("booking/{id}")
    public ResponseEntity<BookingDto> getBookingById(@RequestParam UUID id){
        BookingDto response = BOOKING_SERVICE.getBookingById(id);
        return ResponseEntity.ok(response);
    }
    @GetMapping("booking/bookings")
    public ResponseEntity<List<BookingDto>> getUserBookings(@AuthenticationPrincipal CustomUserDetails userDetails){
        List<BookingDto> response= BOOKING_SERVICE.getBookingsByEmail(userDetails.getUsername());
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @PostMapping("booking/create")
    public ResponseEntity<BookingDto> createBooking(@AuthenticationPrincipal CustomUserDetails userDetails,@RequestBody CreateBookingRequest bookingRequest){
        BookingDto response = BOOKING_SERVICE.createBooking(bookingRequest, userDetails.getUsername());
        return new ResponseEntity<>(response,HttpStatus.CREATED);
    }

    @PostMapping("booking/{id}/update")
    public ResponseEntity<BookingDto> updateBooking(@RequestBody UpdateBookingRequest bookingDto, @PathVariable("id") UUID id){
        BookingDto response = BOOKING_SERVICE.updateBooking(bookingDto, id);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @DeleteMapping("booking/{id}/cancel")
    public ResponseEntity<String> cancelBooking(@PathVariable UUID id){
        BOOKING_SERVICE.cancelBooking(id);
        return new ResponseEntity<>("Booking Canceled", HttpStatus.OK);
    }
}
