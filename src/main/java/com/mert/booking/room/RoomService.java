package com.mert.booking.room;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.mert.booking.hotel.Hotel;
import com.mert.booking.hotel.HotelRepository;

@Service
public class RoomService {
    
    private final HotelRepository hotelRepository;
    private final RoomRepository roomRepository;

    public RoomService(HotelRepository hotelRepository, RoomRepository roomRepository) {
        this.hotelRepository = hotelRepository;
        this.roomRepository = roomRepository;
    }

    public List<Room> findByHotel(Long hotelId) {
        return roomRepository.findByHotelId(hotelId);
    }

    public Optional<Room> create(Room room, Long hotelId) {
        return hotelRepository.findById(hotelId).map(hotel -> {
            room.setHotel(hotel);
            return roomRepository.save(room);
        });
    }

    public List<Room> search(String city, Integer guests, BigDecimal pricePerNight) {
        return roomRepository.findByHotelCityIgnoreCaseAndCapacityGreaterThanEqualAndPricePerNightLessThanEqual(city, guests, pricePerNight);
    }
}
