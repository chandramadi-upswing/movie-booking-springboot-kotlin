package com.chandramadi.movie_booking.repository

import com.chandramadi.movie_booking.model.Booking
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

import java.util.UUID

@Repository
interface BookingRepository: JpaRepository<Booking, UUID> {
    // check if booking exists by showId and seatId
    fun existsByShowIdAndSeatId(showId:UUID, seatId: UUID): Boolean
}
