package com.mert.booking.booking;

import java.time.LocalDate;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record BookingRequest(
    @NotNull Long userId,
    @NotNull Long roomId,
    @NotNull @Positive Integer guests,
    @NotNull LocalDate checkInDate,
    @NotNull LocalDate checkOutDate) {
}
