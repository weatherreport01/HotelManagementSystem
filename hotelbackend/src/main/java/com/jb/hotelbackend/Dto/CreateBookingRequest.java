package com.jb.hotelbackend.Dto;

import com.jb.hotelbackend.Entity.RoomType;

import java.time.LocalDate;

public class CreateBookingRequest {
    private LocalDate toDate;
    private LocalDate fromDate;
    private RoomType roomType;
    private String notes;
    private int numberOfPeople;

    public CreateBookingRequest() {
    }

    public CreateBookingRequest(LocalDate toDate, LocalDate fromDate, RoomType roomType, String notes, int numberOfPeople) {
        this.toDate = toDate;
        this.fromDate = fromDate;
        this.roomType = roomType;
        this.notes = notes;
        this.numberOfPeople = numberOfPeople;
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
}
