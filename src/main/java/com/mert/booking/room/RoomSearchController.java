package com.mert.booking.room;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

// This searches all the hotels
@RestController
@RequestMapping("/api/rooms")
public class RoomSearchController {

    private final RoomService roomService;

    public  RoomSearchController(RoomService roomService) {
        this.roomService = roomService;
    }

    @GetMapping("/search")
    public List<Room> search(@RequestParam String city, @RequestParam Integer guests, @RequestParam BigDecimal maxPrice) {
        return roomService.search(city, guests, maxPrice);
    }

}
