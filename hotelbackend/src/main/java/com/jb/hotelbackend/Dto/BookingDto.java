package com.jb.hotelbackend.Dto;

import com.jb.hotelbackend.Entity.RoomType;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

public class BookingDto {
    private UUID bookingId;
    private Long roomNumber;
    private LocalDateTime fromDate;
    private LocalDateTime toDate;
    private String notes;
    private int numberOfPeople;
    private LocalDateTime checkedInAt;
    private LocalDateTime checkedOutAt;
    private RoomType roomType;
    private double totalToPay;

    public BookingDto() {
    }

    public BookingDto(UUID bookingId, Long roomNumber, LocalDateTime fromDate, LocalDateTime toDate, String notes, RoomType roomType, int numberOfPeople, LocalDateTime checkedInAt, LocalDateTime checkedOutAt, double total) {
        this.bookingId = bookingId;
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.fromDate = fromDate;
        this.toDate = toDate;
        this.notes = notes;
        this.numberOfPeople = numberOfPeople;
        this.checkedInAt = checkedInAt;
        this.checkedOutAt = checkedOutAt;
        this.totalToPay = total;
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

    public LocalDateTime getFromDate() {
        return fromDate;
    }

    public void setFromDate(LocalDateTime fromDate) {
        this.fromDate = fromDate;
    }

    public LocalDateTime getToDate() {
        return toDate;
    }

    public void setToDate(LocalDateTime toDate) {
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

    public LocalDateTime getCheckedInAt() {
        return checkedInAt;
    }

    public void setCheckedInAt(LocalDateTime checkedInAt) {
        this.checkedInAt = checkedInAt;
    }

    public LocalDateTime getCheckedOutAt() {
        return checkedOutAt;
    }

    public void setCheckedOutAt(LocalDateTime checkedOutAt) {
        this.checkedOutAt = checkedOutAt;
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
