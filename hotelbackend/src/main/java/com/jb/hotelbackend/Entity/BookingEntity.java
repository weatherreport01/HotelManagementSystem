package com.jb.hotelbackend.Entity;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalTime;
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

    private LocalDate fromDate;
    private LocalDate toDate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "userId")
    private UserEntity user;

    private String notes;
    private int numberOfPeople;
    @Enumerated(EnumType.STRING)
    private BookingStatus status;
    private LocalTime checkInFrom;
    private LocalTime checkOutBy;
    private double totalToPay;
    @Version
    private Long version;

    public BookingEntity() {
    }

    public BookingEntity(UUID bookingId, RoomEntity room, LocalDate fromDate, LocalDate toDate, UserEntity user, String notes, int numberOfPeople, BookingStatus status, LocalTime checkInFrom, LocalTime checkOutBy, double totalToPay) {
        this.bookingId = bookingId;
        this.room = room;
        this.fromDate = fromDate;
        this.toDate = toDate;
        this.user = user;
        this.notes = notes;
        this.numberOfPeople = numberOfPeople;
        this.status = status;
        this.checkInFrom = checkInFrom;
        this.checkOutBy = checkOutBy;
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
        return numberOfPeople == booking.numberOfPeople && Objects.equals(bookingId, booking.bookingId) && Objects.equals(room, booking.room) && Objects.equals(fromDate, booking.fromDate) && Objects.equals(toDate, booking.toDate) && Objects.equals(user, booking.user) && Objects.equals(notes, booking.notes) && status == booking.status && Objects.equals(checkInFrom, booking.checkInFrom) && Objects.equals(checkOutBy, booking.checkOutBy);
    }

    @Override
    public int hashCode() {
        return Objects.hash(bookingId, room, fromDate, toDate, user, notes, numberOfPeople, status, checkInFrom, checkOutBy);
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
                ", checkInFrom=" + checkInFrom +
                ", checkOutBy=" + checkOutBy +
                '}';
    }
}
