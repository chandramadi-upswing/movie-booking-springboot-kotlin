package com.chandramadi.movie_booking.controller

import com.chandramadi.movie_booking.model.Booking
import com.chandramadi.movie_booking.service.BookingService
import org.springframework.web.bind.annotation.*

import java.util.UUID

@RestController
@RequestMapping("/bookings")
class BookingController(private val bookingService: BookingService) {

    fun bookSeat(
        @PathVariable showId: UUID,
        @PathVariable seatId: UUID,
        @RequestParam userName: String
    ): Booking {
        return bookingService.bookSeat(showId, seatId, userName);
    }
}
