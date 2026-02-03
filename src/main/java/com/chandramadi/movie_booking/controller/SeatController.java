package com.chandramadi.movie_booking.controller;

import com.chandramadi.movie_booking.model.Seat;
import com.chandramadi.movie_booking.service.SeatService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/seats")
public class SeatController {

    private final SeatService seatService;

    public SeatController(SeatService seatService) {
        this.seatService = seatService;
    }

    // Create a seat for a theatre
    @PostMapping("/theatre/{theatreId}")
    public Seat createSeat(@PathVariable UUID theatreId, @RequestBody Seat seat) {
        return seatService.createSeat(theatreId, seat);
    }

    // Get all seats of a theatre
    @GetMapping("/theatre/{theatreId}")
    public List<Seat> getSeatByTheatre(@PathVariable UUID theatreId) {
        return seatService.getSeatByTheatre(theatreId);
    }

    // Update seat status (AVAILABLE / BOOKED)
    @PostMapping("/{seatId}/status")
    public Seat updateSeatStatus(@PathVariable UUID seatId, @RequestParam String status) {
        return seatService.updateSeatStatus(seatId, status);
    }

    // Delete a seat
    @DeleteMapping("/{seatId}")
    public void deleteSeat(@PathVariable UUID seatId) {
        seatService.deleteSeat(seatId);
    }
}
