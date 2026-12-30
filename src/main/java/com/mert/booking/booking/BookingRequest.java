package com.mert.booking.booking;

import java.time.LocalDate;

import jakarta.validation.constraints.NotNull;

public record BookingRequest(
    @NotNull Long userId,
    @NotNull Long roomId,
    @NotNull LocalDate checkInDate,
    @NotNull LocalDate checkOutDate) {
}
