package com.chandramadi.movie_booking.controller

import com.chandramadi.movie_booking.model.Movie
import com.chandramadi.movie_booking.service.MovieService
import org.springframework.web.bind.annotation.*
import java.util.UUID

@RestController
@RequestMapping("/movies")
class MovieController(private val movieService: MovieService) {

    // Create a movie
    @PostMapping
    fun createMovie(@RequestBody movie: Movie): Movie {
        return movieService.createMovie(movie)
    }

    // Get movie by movieId
    @GetMapping("/{movieId}")
    fun getMovieById(@PathVariable movieId: UUID): Movie {
        return movieService.getMovieById(movieId)
    }

    // Get all movies
    @GetMapping
    fun getAllMovies(): List<Movie> {
        return movieService.getAllMovies()
    }

    // Delete a movie by movie id
    @DeleteMapping("/{movieId}")
    fun deleteMovie(@PathVariable movieId: UUID) {
        movieService.deleteMovie(movieId)
    }
}
