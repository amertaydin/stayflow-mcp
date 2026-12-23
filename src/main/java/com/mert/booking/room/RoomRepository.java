package com.mert.booking.room;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface RoomRepository extends JpaRepository<Room, Long> {

    List<Room> findByHotelId(Long hotelId);

    List<Room> findByHotelCityIgnoreCaseAndCapacityGreaterThanEqualAndPricePerNightLessThanEqual(String city, Integer guests, BigDecimal pricePerNight);

}
