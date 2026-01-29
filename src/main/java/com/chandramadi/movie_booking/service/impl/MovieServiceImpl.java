package com.chandramadi.movie_booking.service.impl;

import com.chandramadi.movie_booking.exception.ResourceNotFoundException;
import com.chandramadi.movie_booking.model.Movie;
import com.chandramadi.movie_booking.repository.MovieRepository;

import com.chandramadi.movie_booking.service.MovieService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class MovieServiceImpl implements MovieService {

    private MovieRepository movieRepository;

    public MovieServiceImpl(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }

    // Create movies
    @Override
    public Movie createMovie(Movie movie) {
        return movieRepository.save(movie);
    }

    @Override
    public Movie getMovieById(UUID movieId) {
        return movieRepository.findById(movieId)
                .orElseThrow(()->
                        new ResourceNotFoundException("Movie Not found with Id: "+movieId)
                );
    }

    @Override
    public List<Movie> getAllMovies(){
        return movieRepository.findAll();
    }

    @Override
    public void deleteMovie(UUID movieId){
        Movie movie = getMovieById(movieId);
        movieRepository.delete(movie);
    }
}
