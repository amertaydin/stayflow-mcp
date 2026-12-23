package com.mert.booking.payment;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.mert.booking.booking.Booking;
import com.mert.booking.common.BaseEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Entity 
@Table(name = "payments")
@Getter @Setter
public class Payment extends BaseEntity {

    @NotNull
    private BigDecimal amount;

    @NotNull
    private LocalDateTime paymentDate;

    @Enumerated (EnumType.STRING)
    private PaymentStatus status; // Enum, I need to create a PaymentStatus enum.

    @OneToOne
    @JoinColumn (name = "booking_id", nullable = false) // foreign key column in the payments table, must be named booking_id, nullable = false means a payment must belong to a booking
    private Booking booking;
}
