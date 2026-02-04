package com.chandramadi.movie_booking.controller

import com.chandramadi.movie_booking.model.Seat
import com.chandramadi.movie_booking.service.SeatService
import org.springframework.web.bind.annotation.*

import java.util.UUID

@RestController
@RequestMapping("/seats")
class SeatController(private val seatService: SeatService, service: SeatService) {

    // Create a seat for a theatre
    @PostMapping("/theatre/{theatreId}")
    fun createSeat(
        @PathVariable theatreId: UUID,
        @RequestBody seat: Seat
    ): Seat {
        return seatService.createSeat(theatreId, seat);
    }

    // Get all seats of a theatre
    @GetMapping("/theatre/{theatreId}")
    fun getSeatByTheatre(@PathVariable theatreId : UUID): List<Seat> {
        return seatService.getSeatByTheatre(theatreId)
    }

    // Update seat status (AVAILABLE / BOOKED)
    @PostMapping("/{seatId}/status")
    fun updateSeatStatus(@PathVariable seatId: UUID, @RequestParam status: String):Seat {
        return seatService.updateSeatStatus(seatId, status)
    }

    // Delete a seat
    @DeleteMapping("/{seatId}")
    fun deleteSeat(@PathVariable seatId: UUID) {
        seatService.deleteSeat(seatId)
    }
}
