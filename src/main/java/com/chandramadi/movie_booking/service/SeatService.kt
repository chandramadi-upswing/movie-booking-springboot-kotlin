package com.chandramadi.movie_booking.service

import com.chandramadi.movie_booking.model.Seat

import java.util.UUID

interface SeatService {

    fun createSeat(theatreId: UUID, seat: Seat): Seat

    fun getSeatByTheatre(theatreId: UUID): List<Seat>

    fun updateSeatStatus(seatId: UUID, status: String): Seat

    fun deleteSeat(seatId: UUID)
}
