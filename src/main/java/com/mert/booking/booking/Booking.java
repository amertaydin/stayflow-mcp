package com.mert.booking.booking;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.mert.booking.common.BaseEntity;
import com.mert.booking.room.Room;
import com.mert.booking.user.User;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Entity 
@Table (name = "bookings")
@Getter @Setter
public class Booking extends BaseEntity {

    @NotNull
    private LocalDate checkInDate;

    @NotNull
    private LocalDate checkOutDate;

    @NotNull
    private BigDecimal totalPrice;

    @Enumerated (EnumType.STRING)
    private BookingStatus status; // Enum, I need to create a BookingStatus enum, with values like PENDING, CONFIRMED, CANCELLED, etc.

    private Integer guests;

    @ManyToOne
    @JoinColumn (name = "user_id", nullable = false) // foreign key column in the bookings table, must be named user_id, nullable = false means a booking must belong to a user
    private User user;

    @ManyToOne
    @JoinColumn (name = "room_id", nullable = false) // foreign key column in the bookings table, must be named room_id, nullable = false means a booking must belong to a room
    private Room room;
}
