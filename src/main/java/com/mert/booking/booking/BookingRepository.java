package com.mert.booking.booking;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    // true if the room already has a booking that overlaps these dates
    boolean existsByRoomIdAndStatusNotAndCheckInDateLessThanAndCheckOutDateGreaterThan(Long roomId, BookingStatus status, LocalDate checkOut, LocalDate checkIn);

    List<Booking> findByUserId(Long userId);
} 
