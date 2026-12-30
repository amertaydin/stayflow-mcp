package com.mert.booking.booking;

import java.math.BigDecimal;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.mert.booking.room.Room;
import com.mert.booking.room.RoomRepository;
import com.mert.booking.user.User;
import com.mert.booking.user.UserRepository;

@Service
public class BookingService {

    private RoomRepository roomRepository;
    private UserRepository userRepository;
    private BookingRepository bookingRepository;

    public BookingService(RoomRepository roomRepository, UserRepository userRepository, BookingRepository bookingRepository) {
        this.roomRepository = roomRepository;
        this.userRepository = userRepository;
        this.bookingRepository = bookingRepository;
    }

    //findByiD
    public Optional<BookingResponse> findById(Long id) {
        return bookingRepository.findById(id).map(BookingResponse::from);
    }

    //findByUserId
    public List<BookingResponse> findByUserId(Long userId) {
        return bookingRepository.findByUserId(userId).stream().map(BookingResponse::from).toList();
    }

    //create
    @Transactional
    public BookingResponse create(BookingRequest request) {
        // checkout must be after checkin // bad request
        if (!request.checkOutDate().isAfter(request.checkInDate())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Check-out must be after check-in");
        }

        // check user / not found
        User user = userRepository.findById(request.userId()).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));

        // check room / not found
        Room room = roomRepository.findById(request.roomId()).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Room not found"));

        // too many guests / bad request
        if (request.guests() > room.getCapacity()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Not enough capacity");
        }

        // dates already taken / conflict
        boolean taken = bookingRepository.existsByRoomIdAndStatusNotAndCheckInDateLessThanAndCheckOutDateGreaterThan(request.roomId(), BookingStatus.CANCELLED, request.checkOutDate(), request.checkInDate());
        
        if (taken) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Room is already booked for these dates");
        }

        // set the price
        long nights = ChronoUnit.DAYS.between(request.checkInDate(),request.checkOutDate());
        BigDecimal totalPrice = room.getPricePerNight().multiply(BigDecimal.valueOf(nights));
        
        Booking booking = new Booking();
        booking.setCheckInDate(request.checkInDate());
        booking.setCheckOutDate(request.checkOutDate());
        booking.setGuests(request.guests());
        booking.setRoom(room);
        booking.setUser(user);
        booking.setStatus(BookingStatus.PENDING); // not paid yet
        booking.setTotalPrice(totalPrice);


        Booking saved = bookingRepository.save(booking);
        return BookingResponse.from(saved);
    }

    //cancel
    
}
