package com.chandramadi.movie_booking.repository;

import com.chandramadi.movie_booking.model.Show;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ShowRepository extends JpaRepository<Show, UUID> {
}
