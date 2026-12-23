package com.mert.booking.hotel;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

@Service
public class HotelService {
    
    private final HotelRepository hotelRepository;

    public HotelService(HotelRepository hotelRepository) {
        this.hotelRepository = hotelRepository;
    }

    public List<Hotel> findAll() {
        return hotelRepository.findAll();
    }

    public Optional<Hotel> findById(Long id) {
        return hotelRepository.findById(id);
    }

    public Hotel create(Hotel hotel) {
        return hotelRepository.save(hotel);
    }
}
