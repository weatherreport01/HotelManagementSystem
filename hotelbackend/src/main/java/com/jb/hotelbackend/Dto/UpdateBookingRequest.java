package com.jb.hotelbackend.Dto;

import com.jb.hotelbackend.Entity.RoomType;

import java.time.LocalDate;
import java.time.LocalTime;

public class UpdateBookingRequest {
    private long roomNumber;
    private LocalDate toDate;
    private LocalDate fromDate;
    private RoomType roomType;
    private String notes;
    private int numberOfPeople;
    private LocalTime checkInFrom;
    private LocalTime checkOutBy;

    public UpdateBookingRequest() {
    }

    public UpdateBookingRequest(long roomNumber, LocalDate toDate, LocalDate fromDate, RoomType roomType, String notes, int numberOfPeople, LocalTime checkInFrom, LocalTime checkOutBy) {
        this.roomNumber = roomNumber;
        this.toDate = toDate;
        this.fromDate = fromDate;
        this.roomType = roomType;
        this.notes = notes;
        this.numberOfPeople = numberOfPeople;
        this.checkInFrom = checkInFrom;
        this.checkOutBy = checkOutBy;
    }

    public long getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(long roomNumber) {
        this.roomNumber = roomNumber;
    }

    public LocalDate getToDate() {
        return toDate;
    }

    public void setToDate(LocalDate toDate) {
        this.toDate = toDate;
    }

    public LocalDate getFromDate() {
        return fromDate;
    }

    public void setFromDate(LocalDate fromDate) {
        this.fromDate = fromDate;
    }

    public RoomType getRoomType() {
        return roomType;
    }

    public void setRoomType(RoomType roomType) {
        this.roomType = roomType;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public int getNumberOfPeople() {
        return numberOfPeople;
    }

    public void setNumberOfPeople(int numberOfPeople) {
        this.numberOfPeople = numberOfPeople;
    }

    public LocalTime getCheckInFrom() {
        return checkInFrom;
    }

    public void setCheckInFrom(LocalTime checkInFrom) {
        this.checkInFrom = checkInFrom;
    }

    public LocalTime getCheckOutBy() {
        return checkOutBy;
    }

    public void setCheckOutBy(LocalTime checkOutBy) {
        this.checkOutBy = checkOutBy;
    }
}
