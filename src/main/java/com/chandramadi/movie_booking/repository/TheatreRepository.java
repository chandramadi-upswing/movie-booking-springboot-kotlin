package com.chandramadi.movie_booking.repository;

import com.chandramadi.movie_booking.model.Theatre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface TheatreRepository extends JpaRepository<Theatre, UUID> {

    // To check if theatre already exists before creating a new one
    boolean existsByNameAndCity(String name, String city);

    // used in updating a theatre
    Optional<Theatre> findByNameAndCity(String name,String city);

}
