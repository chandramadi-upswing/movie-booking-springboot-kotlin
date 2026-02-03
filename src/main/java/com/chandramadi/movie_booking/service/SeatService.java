package com.chandramadi.movie_booking.service;

import com.chandramadi.movie_booking.model.Seat;

import java.util.List;
import java.util.UUID;

public interface SeatService {

    Seat createSeat(UUID theatreId, Seat seat);

    List<Seat> getSeatByTheatre(UUID theatreId);

    Seat updateSeatStatus(UUID seatId, String status);

    void deleteSeat(UUID seatId);
}
