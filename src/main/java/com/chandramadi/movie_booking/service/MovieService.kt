package com.chandramadi.movie_booking.service;

import com.chandramadi.movie_booking.model.Movie;

import java.util.UUID;

interface MovieService {

    fun createMovie(movie: Movie): Movie

    fun getMovieById(movieId: UUID): Movie

    fun getAllMovies(): List<Movie>

    fun deleteMovie(movieId: UUID)

}
