package com.chandramadi.movie_booking.service;

import com.chandramadi.movie_booking.model.Movie;

import java.util.List;
import java.util.UUID;

public interface MovieService {

    Movie createMovie(Movie movie);

    Movie getMovieById(UUID movieId);

    List<Movie> getAllMovies();

    void deleteMovie(UUID movieId);

}
