package com.jb.hotelbackend.Entity;

import jakarta.persistence.Entity;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
public class Booking {
    private UUID bookingId;
    private UUID roomId;
    private LocalDateTime fromDate;
    private LocalDateTime toDate;
    private UUID userId;
    private String notes;
    private int numberOfPeople;
    private BookingStatus status;
    private LocalDateTime checkedInAt;
    private LocalDateTime checkedOutAt;

    public Booking(UUID bookingId, UUID roomId, LocalDateTime fromDate, LocalDateTime toDate, UUID userId, String notes, int numberOfPeople, BookingStatus status, LocalDateTime checkedInAt, LocalDateTime checkedOutAt) {
        this.bookingId = bookingId;
        this.roomId = roomId;
        this.fromDate = fromDate;
        this.toDate = toDate;
        this.userId = userId;
        this.notes = notes;
        this.numberOfPeople = numberOfPeople;
        this.status = status;
        this.checkedInAt = checkedInAt;
        this.checkedOutAt = checkedOutAt;
    }

    public Booking() {
    }

    public UUID getBookingId() {
        return bookingId;
    }

    public void setBookingId(UUID bookingId) {
        this.bookingId = bookingId;
    }

    public UUID getRoomId() {
        return roomId;
    }

    public void setRoomId(UUID roomId) {
        this.roomId = roomId;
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

    public UUID getUserId() {
        return userId;
    }

    public void setUserId(UUID userId) {
        this.userId = userId;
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

    public BookingStatus getStatus() {
        return status;
    }

    public void setStatus(BookingStatus status) {
        this.status = status;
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
}
