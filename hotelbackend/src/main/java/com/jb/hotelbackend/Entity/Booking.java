package com.jb.hotelbackend.Entity;

import jakarta.persistence.Entity;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

@Entity
public class Booking {
    private UUID bookingId;
    private Long roomNumber;
    private LocalDateTime fromDate;
    private LocalDateTime toDate;
    private UUID userId;
    private String notes;
    private int numberOfPeople;
    private BookingStatus status;
    private LocalDateTime checkedInAt;
    private LocalDateTime checkedOutAt;

    public Booking(UUID bookingId, Long roomNumber, LocalDateTime fromDate, UUID userId, LocalDateTime toDate, String notes, int numberOfPeople, BookingStatus status, LocalDateTime checkedInAt, LocalDateTime checkedOutAt) {
        this.bookingId = bookingId;
        this.roomNumber = roomNumber;
        this.fromDate = fromDate;
        this.userId = userId;
        this.toDate = toDate;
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

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Booking booking = (Booking) o;
        return numberOfPeople == booking.numberOfPeople && Objects.equals(bookingId, booking.bookingId) && Objects.equals(roomNumber, booking.roomNumber) && Objects.equals(fromDate, booking.fromDate) && Objects.equals(toDate, booking.toDate) && Objects.equals(userId, booking.userId) && Objects.equals(notes, booking.notes) && status == booking.status && Objects.equals(checkedInAt, booking.checkedInAt) && Objects.equals(checkedOutAt, booking.checkedOutAt);
    }

    @Override
    public int hashCode() {
        return Objects.hash(bookingId, roomNumber, fromDate, toDate, userId, notes, numberOfPeople, status, checkedInAt, checkedOutAt);
    }

    @Override
    public String toString() {
        return "Booking{" +
                "bookingId=" + bookingId +
                ", roomNumber=" + roomNumber +
                ", fromDate=" + fromDate +
                ", toDate=" + toDate +
                ", userId=" + userId +
                ", notes='" + notes + '\'' +
                ", numberOfPeople=" + numberOfPeople +
                ", status=" + status +
                ", checkedInAt=" + checkedInAt +
                ", checkedOutAt=" + checkedOutAt +
                '}';
    }
}
