package com.jb.hotelbackend.Dto;

import com.jb.hotelbackend.Entity.RoomType;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;

public class BookingDto {
    private UUID bookingId;
    private Long roomNumber;
    private LocalDate fromDate;
    private LocalDate toDate;
    private String notes;
    private int numberOfPeople;
    private LocalTime checkInFrom;
    private LocalTime checkOutBy;
    private RoomType roomType;
    private double totalToPay;

    public BookingDto() {
    }

    public BookingDto(UUID bookingId, Long roomNumber, LocalDate fromDate, LocalDate toDate, String notes, int numberOfPeople, LocalTime checkInFrom, LocalTime checkOutBy, RoomType roomType, double totalToPay) {
        this.bookingId = bookingId;
        this.roomNumber = roomNumber;
        this.fromDate = fromDate;
        this.toDate = toDate;
        this.notes = notes;
        this.numberOfPeople = numberOfPeople;
        this.checkInFrom = checkInFrom;
        this.checkOutBy = checkOutBy;
        this.roomType = roomType;
        this.totalToPay = totalToPay;
    }

    public UUID getBookingId() {
        return bookingId;
    }

    public void setBookingId(UUID bookingId) {
        this.bookingId = bookingId;
    }

    public Long getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(Long roomNumber) {
        this.roomNumber = roomNumber;
    }

    public LocalDate getFromDate() {
        return fromDate;
    }

    public void setFromDate(LocalDate fromDate) {
        this.fromDate = fromDate;
    }

    public LocalDate getToDate() {
        return toDate;
    }

    public void setToDate(LocalDate toDate) {
        this.toDate = toDate;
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

    public void setCheckOutBy(LocalTime checkedOutAt) {
        this.checkOutBy = checkedOutAt;
    }

    public RoomType getRoomType() {
        return roomType;
    }

    public void setRoomType(RoomType roomType) {
        this.roomType = roomType;
    }

    public double getTotalToPay() {
        return totalToPay;
    }

    public void setTotalToPay(double totalToPay) {
        this.totalToPay = totalToPay;
    }
}
