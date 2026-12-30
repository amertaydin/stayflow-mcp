package com.mert.booking.booking;

import java.math.BigDecimal;
import java.time.LocalDate;

public record BookingResponse(
    Long id,
    Long userId,
    Long roomId,
    Integer guests,
    LocalDate checkInDate,
    LocalDate checkOutDate,
    BigDecimal totalPrice,
    BookingStatus status) {

    static BookingResponse from(Booking booking) {
        return new BookingResponse(
            booking.getId(),
            booking.getUser().getId(),
            booking.getRoom().getId(),
            booking.getGuests(),
            booking.getCheckInDate(),
            booking.getCheckOutDate(),
            booking.getTotalPrice(),
            booking.getStatus()
        );
    }
}
