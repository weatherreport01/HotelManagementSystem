package com.jb.hotelbackend.Entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

@Entity
public class BookingEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID bookingId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "roomNumber")
    private RoomEntity room;

    private LocalDateTime fromDate;
    private LocalDateTime toDate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "userId")
    private UserEntity user;

    private String notes;
    private int numberOfPeople;
    @Enumerated(EnumType.STRING)
    private BookingStatus status;
    private LocalDateTime checkedInAt;
    private LocalDateTime checkedOutAt;
    private double totalToPay;
    @Version
    private Long version;

    public BookingEntity() {
    }

    public BookingEntity(UUID bookingId, RoomEntity room, LocalDateTime fromDate, LocalDateTime toDate, UserEntity user, String notes, int numberOfPeople, BookingStatus status, LocalDateTime checkedInAt, LocalDateTime checkedOutAt, double totalToPay) {
        this.bookingId = bookingId;
        this.room = room;
        this.fromDate = fromDate;
        this.toDate = toDate;
        this.user = user;
        this.notes = notes;
        this.numberOfPeople = numberOfPeople;
        this.status = status;
        this.checkedInAt = checkedInAt;
        this.checkedOutAt = checkedOutAt;
        this.totalToPay = totalToPay;
    }

    public UUID getBookingId() {
        return bookingId;
    }

    public RoomEntity getRoom() {
        return room;
    }

    public void setRoom(RoomEntity room) {
        this.room = room;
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

    public UserEntity getUser() {
        return user;
    }

    public void setUser(UserEntity user) {
        this.user = user;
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

    public double getTotalToPay() {
        return totalToPay;
    }

    public void setTotalToPay(double totalToPay) {
        this.totalToPay = totalToPay;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        BookingEntity booking = (BookingEntity) o;
        return numberOfPeople == booking.numberOfPeople && Objects.equals(bookingId, booking.bookingId) && Objects.equals(room, booking.room) && Objects.equals(fromDate, booking.fromDate) && Objects.equals(toDate, booking.toDate) && Objects.equals(user, booking.user) && Objects.equals(notes, booking.notes) && status == booking.status && Objects.equals(checkedInAt, booking.checkedInAt) && Objects.equals(checkedOutAt, booking.checkedOutAt);
    }

    @Override
    public int hashCode() {
        return Objects.hash(bookingId, room, fromDate, toDate, user, notes, numberOfPeople, status, checkedInAt, checkedOutAt);
    }

    @Override
    public String toString() {
        return "Booking{" +
                "bookingId=" + bookingId +
                ", room=" + room +
                ", fromDate=" + fromDate +
                ", toDate=" + toDate +
                ", user=" + user +
                ", notes='" + notes + '\'' +
                ", numberOfPeople=" + numberOfPeople +
                ", status=" + status +
                ", checkedInAt=" + checkedInAt +
                ", checkedOutAt=" + checkedOutAt +
                '}';
    }
}
