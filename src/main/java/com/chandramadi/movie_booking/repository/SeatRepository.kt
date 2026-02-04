package com.chandramadi.movie_booking.repository;

import com.chandramadi.movie_booking.model.Seat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
interface SeatRepository: JpaRepository<Seat, UUID> {

    // Kotlin nullable 'Seat?' replaces 'Optional<Seat>'
    fun findByTheatreIdAndSeatNumber(theatreId: UUID, seatNumber: String): Seat?

    fun findByTheatreId(theatreId: UUID): List<Seat>
}
