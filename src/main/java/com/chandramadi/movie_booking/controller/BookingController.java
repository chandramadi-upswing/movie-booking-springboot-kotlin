package com.chandramadi.movie_booking.controller;

import com.chandramadi.movie_booking.model.Booking;
import com.chandramadi.movie_booking.service.BookingService;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/bookings")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping("/shows/{showId}/seats/{seatId}/bookings")
    public Booking bookSeat(@PathVariable UUID showId,
                            @PathVariable UUID seatId,
                            @RequestParam String userName
                            ) {
        return bookingService.bookSeat(showId, seatId, userName);
    }
}
