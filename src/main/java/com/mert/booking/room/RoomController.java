package com.mert.booking.room;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/hotels/{hotelId}/rooms")
public class RoomController {

    private final RoomService roomService;

    public RoomController(RoomService roomService) {
        this.roomService = roomService;
    }

    @GetMapping
    public List<Room> getAll(@PathVariable Long hotelId) {
        return roomService.findByHotel(hotelId);
    }

    @PostMapping
    public ResponseEntity<Room> create(@Valid @RequestBody Room room, @PathVariable Long hotelId) {
        return roomService.create(room, hotelId).map(created -> ResponseEntity.status(HttpStatus.CREATED).body(created)).orElse(ResponseEntity.notFound().build());
    }

}
