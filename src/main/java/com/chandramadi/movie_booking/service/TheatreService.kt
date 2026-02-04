package com.chandramadi.movie_booking.service

import com.chandramadi.movie_booking.model.Theatre

import java.util.UUID

interface TheatreService {

    fun createTheatre(theatre: Theatre): Theatre

    fun deleteTheatre(theatreId: UUID)

    fun getTheatreById(theatreId: UUID): Theatre

    fun updateTheatre(theatre: Theatre): Theatre

    fun getAllTheatre(): List<Theatre>
}
