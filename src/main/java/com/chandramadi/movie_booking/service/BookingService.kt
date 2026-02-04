package com.chandramadi.movie_booking.service;

import com.chandramadi.movie_booking.model.Booking;

import java.util.UUID;

interface BookingService {

    fun bookSeat(showId:UUID, seatId: UUID, userName: String): Booking
}
