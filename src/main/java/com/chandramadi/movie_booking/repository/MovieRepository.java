package com.chandramadi.movie_booking.repository;

import com.chandramadi.movie_booking.model.Movie;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface MovieRepository extends JpaRepository<Movie, UUID> {
}
