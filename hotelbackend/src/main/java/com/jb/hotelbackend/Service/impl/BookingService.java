package com.jb.hotelbackend.Service.impl;

import com.jb.hotelbackend.Dto.BookingDto;
import com.jb.hotelbackend.Dto.RoomDto;
import com.jb.hotelbackend.Entity.Booking;
import com.jb.hotelbackend.Entity.BookingStatus;
import com.jb.hotelbackend.Entity.Room;
import com.jb.hotelbackend.Repository.BookingRepository;
import com.jb.hotelbackend.Repository.RoomRepository;
import com.jb.hotelbackend.Service.IBookingService;
import com.jb.hotelbackend.Service.IRoomService;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Random;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class BookingService implements IBookingService {

    private BookingRepository bookingRepository;
    private IRoomService roomService; // shouldn't use another service's repository instead use a service
    @Autowired
    public BookingService(BookingRepository bookingRepository,IRoomService roomService) {
        this.bookingRepository = bookingRepository;
        this.roomService = roomService;
    }

    @Override
    @Transactional
    public BookingDto createBooking(BookingDto bookingDto) {

        List<RoomDto> availableRooms = roomService.getAvailableRooms(bookingDto.getRoomType(),bookingDto.getFromDate(),bookingDto.getToDate());

        // should have a custom exception for no available rooms
        if(availableRooms.isEmpty()){
            throw new EntityNotFoundException("No available rooms");
        }

        if(bookingDto.getToDate().isBefore(bookingDto.getFromDate())){
            throw new IllegalArgumentException("Invalid date range");
        }

        Random random = new Random();
        RoomDto pickedRoom = availableRooms.get(random.nextInt(availableRooms.size()));
        Room room = roomService.lockRoomForBooking(pickedRoom.getRoomNumber());


        // check a booking hasn't just been created on the same room that overlaps before we locked the room
        if (bookingRepository.existsByRoomIdAndStatusNotAndFromDateLessThanAndToDateGreaterThan(room.getRoomNumber(),BookingStatus.CANCELLED,
                bookingDto.getToDate(), bookingDto.getFromDate())){
            throw new IllegalArgumentException("Booking already exists"); // need to make an exception for this
        }


        Booking booking = new Booking();
        booking.setStatus(BookingStatus.CONFIRMED);
        booking.setFromDate(bookingDto.getFromDate());
        booking.setToDate(bookingDto.getToDate());
        booking.setNotes(bookingDto.getNotes());
        booking.setRoom(room);
        booking.setNumberOfPeople(bookingDto.getNumberOfPeople());
        booking.setUser(null); // need to setup users
        booking.setCheckedInAt(null);
        booking.setCheckedOutAt(null);

        bookingRepository.saveAndFlush(booking);
        return mapToDto(booking);
    }

    @Override
    @Transactional
    public BookingDto updateBooking(BookingDto bookingDto, UUID id) {



        Booking booking = bookingRepository.findById(id).orElseThrow(()->new EntityNotFoundException("Booking not found"));

        // implement locking to stop overlapping times or rooms


        booking.setNotes(bookingDto.getNotes());
        booking.setRoom(roomService.getRoomEntityById(bookingDto.getRoomNumber()));
        booking.setFromDate(bookingDto.getFromDate());
        booking.setToDate(bookingDto.getToDate());
        booking.setCheckedInAt(bookingDto.getCheckedInAt());
        booking.setCheckedOutAt(bookingDto.getCheckedOutAt());
        booking.setNumberOfPeople(bookingDto.getNumberOfPeople());

        Booking updatedBooking = bookingRepository.save(booking);
        return mapToDto(updatedBooking);
    }

    @Override
    public void cancelBooking(UUID bookingId) {
        Booking booking = bookingRepository.findById(bookingId).orElseThrow(()->new EntityNotFoundException("Booking not found"));
        booking.setStatus(BookingStatus.CANCELLED);
        bookingRepository.save(booking);
    }

    @Override
    public BookingDto getBookingById(UUID id) {
       Booking booking = bookingRepository.findById(id).orElseThrow(()-> new EntityNotFoundException("Booking not found"));
       return mapToDto(booking);
    }

    // need to implement query
    @Override
    public List<BookingDto> getBookingsByName(String name) {
        List<Booking> bookingList = null;

        return bookingList.stream().map(booking -> mapToDto(booking)).collect(Collectors.toList());
    }

    @Override
    public List<BookingDto> getBookingsByEmail(String email) {
        return null;
    }

    private BookingDto mapToDto(Booking booking){
        BookingDto bookingDto = new BookingDto();
        bookingDto.setBookingId(booking.getBookingId());
        bookingDto.setNotes(booking.getNotes());
        bookingDto.setFromDate(booking.getFromDate());
        bookingDto.setToDate(booking.getToDate());
        bookingDto.setNumberOfPeople(booking.getNumberOfPeople());
        bookingDto.setRoomNumber(booking.getRoom().getRoomNumber());
        return bookingDto;
    }


}
