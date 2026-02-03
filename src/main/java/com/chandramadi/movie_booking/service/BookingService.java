package com.chandramadi.movie_booking.service;

import com.chandramadi.movie_booking.model.Booking;

import java.util.UUID;

public interface BookingService {

    Booking bookSeat(UUID showId, UUID seatId, String userName);
}
