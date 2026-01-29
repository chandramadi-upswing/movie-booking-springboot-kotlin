package com.chandramadi.movie_booking.repository;

import com.chandramadi.movie_booking.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface BookingRepository extends JpaRepository<Booking, UUID> {
}
