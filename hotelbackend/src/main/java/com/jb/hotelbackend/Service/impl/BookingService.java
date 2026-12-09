package com.jb.hotelbackend.Service.impl;

import com.jb.hotelbackend.Dto.BookingDto;
import com.jb.hotelbackend.Dto.CreateBookingRequest;
import com.jb.hotelbackend.Dto.RoomDto;
import com.jb.hotelbackend.Dto.UpdateBookingRequest;
import com.jb.hotelbackend.Entity.BookingEntity;
import com.jb.hotelbackend.Entity.BookingStatus;
import com.jb.hotelbackend.Entity.RoomEntity;
import com.jb.hotelbackend.Entity.UserEntity;
import com.jb.hotelbackend.Repository.BookingRepository;
import com.jb.hotelbackend.Repository.UserRepository;
import com.jb.hotelbackend.Service.IBookingService;
import com.jb.hotelbackend.Service.IRoomService;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Random;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class BookingService implements IBookingService {

    private final BookingRepository BOOKING_REPOSITORY;
    private final IRoomService ROOM_SERVICE;
    private final UserRepository USER_REPOSITORY;
    @Autowired
    public BookingService(BookingRepository BOOKING_REPOSITORY, IRoomService ROOM_SERVICE, UserRepository USER_REPOSITORY) {
        this.BOOKING_REPOSITORY = BOOKING_REPOSITORY;
        this.ROOM_SERVICE = ROOM_SERVICE;
        this.USER_REPOSITORY = USER_REPOSITORY;
    }

    @Override
    @Transactional
    public BookingDto createBooking(CreateBookingRequest bookingDto, String userEmail) {

        List<RoomDto> availableRooms = ROOM_SERVICE.getAvailableRooms(bookingDto.getRoomType(),bookingDto.getFromDate(),bookingDto.getToDate());

        if(availableRooms.isEmpty()){
            throw new EntityNotFoundException("No available rooms");
        }

        if(bookingDto.getToDate().isBefore(bookingDto.getFromDate())){
            throw new IllegalArgumentException("Invalid date range");
        }

        Random random = new Random();
        RoomDto pickedRoom = availableRooms.get(random.nextInt(availableRooms.size()));
        RoomEntity room = ROOM_SERVICE.lockRoom(pickedRoom.getRoomId());


        if (BOOKING_REPOSITORY.existsByRoom_RoomIdAndStatusNotAndBookingIdNotAndFromDateLessThanAndToDateGreaterThan(
                room.getRoomId(),
                BookingStatus.CANCELLED,
                null, // no booking id to exclude so is set to null
                bookingDto.getToDate(),
                bookingDto.getFromDate())){
            throw new IllegalArgumentException("Booking already exists");
        }

        UserEntity user = USER_REPOSITORY.findByEmail(userEmail).orElseThrow(()-> new EntityNotFoundException("User not found"));

        BookingEntity booking = new BookingEntity();
        booking.setStatus(BookingStatus.CONFIRMED);
        booking.setFromDate(bookingDto.getFromDate());
        booking.setToDate(bookingDto.getToDate());
        booking.setNotes(bookingDto.getNotes());
        booking.setRoom(room);
        booking.setNumberOfPeople(bookingDto.getNumberOfPeople());
        booking.setUser(user);
        booking.setCheckInFrom(null);
        booking.setCheckOutBy(null);
        booking.setTotalToPay(calculateTotal(bookingDto)); // helper logic needs to be implemented

        BOOKING_REPOSITORY.saveAndFlush(booking);
        return mapToDto(booking);
    }

    @Override
    @Transactional
    public BookingDto updateBooking(UpdateBookingRequest bookingDto, UUID bookingId) {

        BookingEntity booking = BOOKING_REPOSITORY.findById(bookingId).orElseThrow(()->new EntityNotFoundException("Booking not found"));

        UUID roomId = ROOM_SERVICE.getRoomIdFromRoomNumber(bookingDto.getRoomNumber());
        RoomEntity targetRoom = ROOM_SERVICE.lockRoom(roomId);

        if(bookingDto.getToDate().isBefore(bookingDto.getFromDate())){
            throw new IllegalArgumentException("Invalid date range");
        }

        // check if there is already a booking between the time and date on that requested room
        if(BOOKING_REPOSITORY.existsByRoom_RoomIdAndStatusNotAndBookingIdNotAndFromDateLessThanAndToDateGreaterThan(
                roomId,
                BookingStatus.CANCELLED,
                bookingId,
                bookingDto.getToDate(),
                bookingDto.getFromDate()
            )){
                throw new IllegalArgumentException("Overlaps with another booking");
            }


        booking.setNotes(bookingDto.getNotes());
        booking.setRoom(targetRoom);
        booking.setFromDate(bookingDto.getFromDate());
        booking.setToDate(bookingDto.getToDate());
        booking.setCheckInFrom(bookingDto.getCheckInFrom());
        booking.setCheckOutBy(bookingDto.getCheckOutBy());
        booking.setNumberOfPeople(bookingDto.getNumberOfPeople());

        BookingEntity updatedBooking = BOOKING_REPOSITORY.save(booking);
        return mapToDto(updatedBooking);
    }

    @Override
    public void cancelBooking(UUID bookingId) {
        BookingEntity booking = BOOKING_REPOSITORY.findById(bookingId).orElseThrow(()->new EntityNotFoundException("Booking not found"));
        booking.setStatus(BookingStatus.CANCELLED);
        BOOKING_REPOSITORY.save(booking);
    }

    @Override
    public BookingDto getBookingById(UUID id) {
       BookingEntity booking = BOOKING_REPOSITORY.findById(id).orElseThrow(()-> new EntityNotFoundException("Booking not found"));
       return mapToDto(booking);
    }

    @Override
    public List<BookingDto> getBookingsByEmail(String email) {
        List<BookingEntity> userBookings = BOOKING_REPOSITORY.findAllByUser_Email(email);
        return userBookings.stream().map((booking) -> mapToDto(booking)).collect(Collectors.toList());
    }

    private BookingDto mapToDto(BookingEntity booking){
        BookingDto bookingDto = new BookingDto();
        bookingDto.setBookingId(booking.getBookingId());
        bookingDto.setNotes(booking.getNotes());
        bookingDto.setFromDate(booking.getFromDate());
        bookingDto.setToDate(booking.getToDate());
        bookingDto.setNumberOfPeople(booking.getNumberOfPeople());
        bookingDto.setRoomId(booking.getRoom().getRoomId());
        bookingDto.setRoomNumber(booking.getRoom().getRoomNumber());
        bookingDto.setRoomType(booking.getRoom().getRoomType());
        bookingDto.setTotalToPay(booking.getTotalToPay());
        return bookingDto;
    }

    private double calculateTotal(CreateBookingRequest bookingDto){
        long days = ChronoUnit.DAYS.between(bookingDto.getFromDate(),bookingDto.getToDate()) +1;
        return bookingDto.getRoomType().getPricePerDay() * days;
    }

}
