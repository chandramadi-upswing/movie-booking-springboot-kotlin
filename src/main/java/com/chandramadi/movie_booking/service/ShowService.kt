package com.chandramadi.movie_booking.service

import com.chandramadi.movie_booking.model.Show

import java.util.UUID

interface ShowService {

     fun createShow(movieId: UUID, theatreId: UUID, show: Show): Show

     fun getShowById(showId: UUID): Show

}
