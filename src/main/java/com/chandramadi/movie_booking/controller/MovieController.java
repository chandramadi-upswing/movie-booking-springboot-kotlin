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

    @PostMapping
    public Movie createMovie(@RequestBody Movie movie) {
        return movieService.createMovie(movie);
    }

    @GetMapping("/{movieId}")
    public Movie getMovieById(@PathVariable UUID movieId) {
        return movieService.getMovieById(movieId);
    }

    @GetMapping
    public List<Movie> getAllMovie() {
        return movieService.getAllMovies();
    }

    @DeleteMapping("/{movieId}")
    public void deleteMovie(@PathVariable UUID movieId) {
        movieService.deleteMovie(movieId);
    }
}
