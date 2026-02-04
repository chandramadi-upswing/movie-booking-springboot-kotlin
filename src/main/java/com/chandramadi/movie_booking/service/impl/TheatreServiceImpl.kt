package com.chandramadi.movie_booking.service.impl

import com.chandramadi.movie_booking.exception.ResourceAlreadyExistsException
import com.chandramadi.movie_booking.exception.ResourceNotFoundException
import com.chandramadi.movie_booking.model.Theatre
import com.chandramadi.movie_booking.repository.TheatreRepository
import com.chandramadi.movie_booking.service.TheatreService
import org.springframework.stereotype.Service

import java.util.UUID

@Service
class TheatreServiceImpl(

    private val theatreRepository: TheatreRepository

): TheatreService {

    // Before adding new theatre check if it already exists
    override fun createTheatre(theatre: Theatre): Theatre {
        val result: Boolean = theatreRepository.existsByNameAndCity(
            theatre.name ?: "",
            theatre.city ?: ""
        )

        if (result) {
            throw ResourceAlreadyExistsException("Theatre Already exists")
        }

        return theatreRepository.save(theatre)
    }

    override fun deleteTheatre(theatreId: UUID) {
        val theatre: Theatre = getTheatreById(theatreId)
        theatreRepository.delete(theatre)
    }

    override fun getTheatreById(theatreId: UUID): Theatre {
        return theatreRepository.findById(theatreId)
            .orElseThrow {
                ResourceNotFoundException("Theatre $theatreId not found")
            }
    }

    override fun updateTheatre(theatre: Theatre): Theatre {
        val existingTheatre: Theatre = theatreRepository.findByNameAndCity(
            theatre.name ?: "",
            theatre.city ?: ""
        ) ?: throw ResourceNotFoundException("Theatre Not Found")

        existingTheatre.name = theatre.name
        existingTheatre.city = theatre.city

        return theatreRepository.save(existingTheatre);
    }

    override fun getAllTheatre(): List<Theatre> {
        return theatreRepository.findAll()
    }

}
