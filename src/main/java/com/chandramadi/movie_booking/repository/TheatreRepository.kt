package com.chandramadi.movie_booking.repository;

import com.chandramadi.movie_booking.model.Theatre
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

import java.util.UUID;

@Repository
interface TheatreRepository: JpaRepository<Theatre, UUID> {

    // To check if theatre already exists before creating a new one
    fun existsByNameAndCity(name: String, city: String): Boolean

    // used in updating a theatre
    // Returning Theatre? is the Kotlin-idiomatic way to handle Optionals
    fun findByNameAndCity(name: String, city: String): Theatre?

}
