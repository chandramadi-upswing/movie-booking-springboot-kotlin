package com.chandramadi.movie_booking.repository;

import com.chandramadi.movie_booking.model.Seat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface SeatRepository extends JpaRepository<Seat, UUID> {

    Optional<Seat> findByTheatreIdAndSeatNumber(UUID theatreId, String seatNumber);

    List<Seat> findByTheatreId(UUID theatreId);

}
