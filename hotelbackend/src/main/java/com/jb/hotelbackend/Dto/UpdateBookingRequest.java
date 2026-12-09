package com.jb.hotelbackend.Dto;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;

public class UpdateBookingRequest {
    private int roomNumber;
    private LocalDate toDate;
    private LocalDate fromDate;
    private String notes;
    private int numberOfPeople;
    private LocalTime checkInFrom;
    private LocalTime checkOutBy;

    public UpdateBookingRequest() {
    }

    public UpdateBookingRequest(int roomNumber, LocalDate toDate, LocalDate fromDate, String notes, int numberOfPeople, LocalTime checkInFrom, LocalTime checkOutBy) {
        this.roomNumber = roomNumber;
        this.toDate = toDate;
        this.fromDate = fromDate;
        this.notes = notes;
        this.numberOfPeople = numberOfPeople;
        this.checkInFrom = checkInFrom;
        this.checkOutBy = checkOutBy;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(int roomNumber) {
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
