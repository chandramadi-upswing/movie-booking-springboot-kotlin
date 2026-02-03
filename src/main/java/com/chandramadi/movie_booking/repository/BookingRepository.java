package com.chandramadi.movie_booking.repository;

import com.chandramadi.movie_booking.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface BookingRepository extends JpaRepository<Booking, UUID> {
    // check if booking exists by showId and seatId
    boolean existsByShowIdAndSeatId(UUID showId, UUID seatId);
}
