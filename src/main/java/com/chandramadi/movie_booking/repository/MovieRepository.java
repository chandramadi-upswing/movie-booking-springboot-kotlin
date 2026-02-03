package com.chandramadi.movie_booking.repository;

import com.chandramadi.movie_booking.model.Movie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface MovieRepository extends JpaRepository<Movie, UUID> { // JpaRepository<ENTITY, ID_TYPE>
}
