package com.jb.hotelbackend.Dto;

import java.time.LocalDateTime;
import java.util.UUID;

public class BookingDto {
    private UUID bookingId;
    private Long roomNumber;
    private LocalDateTime fromDate;
    private LocalDateTime toDate;
    private String notes;
    private int numberOfPeople;
}
