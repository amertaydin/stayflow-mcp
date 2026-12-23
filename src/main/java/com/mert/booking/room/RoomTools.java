package com.mert.booking.room;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Component;


@Component
public class RoomTools {

    private final RoomService roomService;
    
    public RoomTools(RoomService roomService) {
        this.roomService = roomService;
    }

    @McpTool(name = "search_rooms", description = "Search for rooms by city, number of guests, and maximum price per night in euros. Does not check dates or avavilability.",
        annotations = @McpTool.McpAnnotations(readOnlyHint = true, destructiveHint = false))
        public List<Room> searchRooms(
            @McpToolParam(description = "City name, for example Amsterdam") String city,
            @McpToolParam(description = "Number of guests") Integer guests,
            @McpToolParam(description = "Maximum price per night in euros") BigDecimal maxPrice) {
                return roomService.search(city, guests, maxPrice);
            }
    }

