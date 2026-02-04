package com.chandramadi.movie_booking.service.impl;

import com.chandramadi.movie_booking.exception.ResourceNotFoundException;
import com.chandramadi.movie_booking.model.Movie;
import com.chandramadi.movie_booking.repository.MovieRepository;

import com.chandramadi.movie_booking.service.MovieService;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
class MovieServiceImpl(private val movieRepository: MovieRepository): MovieService {

    // Create movies
    override fun createMovie(movie: Movie): Movie {
        return movieRepository.save(movie);
    }

    override fun getMovieById(movieId: UUID): Movie {
        return movieRepository.findById(movieId)
            .orElseThrow{
                ResourceNotFoundException("Movie Not found with Id: $movieId")
            }
    }

    override fun getAllMovies(): List<Movie> {
        return movieRepository.findAll()
    }

    override fun deleteMovie(movieId: UUID) {
        val movie = getMovieById(movieId)
        movieRepository.delete(movie)
    }
}