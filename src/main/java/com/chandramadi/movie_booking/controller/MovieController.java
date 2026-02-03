package com.chandramadi.movie_booking.controller;

import com.chandramadi.movie_booking.model.Movie;
import com.chandramadi.movie_booking.service.MovieService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/movies")
public class MovieController {

    private MovieService movieService;

    public MovieController(MovieService movieService) {
        this.movieService = movieService;
    }

    // Create a movie
    @PostMapping
    public Movie createMovie(@RequestBody Movie movie) {
        return movieService.createMovie(movie);
    }

    // Get movie by movieId
    @GetMapping("/{movieId}")
    public Movie getMovieById(@PathVariable UUID movieId) {
        return movieService.getMovieById(movieId);
    }

    // Get all movies
    @GetMapping
    public List<Movie> getAllMovie() {
        return movieService.getAllMovies();
    }

    // Delete a movie by movie id
    @DeleteMapping("/{movieId}")
    public void deleteMovie(@PathVariable UUID movieId) {
        movieService.deleteMovie(movieId);
    }
}
