package com.chandramadi.movie_booking.service.impl;

import com.chandramadi.movie_booking.exception.ResourceNotFoundException;
import com.chandramadi.movie_booking.model.Movie;
import com.chandramadi.movie_booking.model.Show;
import com.chandramadi.movie_booking.model.Theatre;
import com.chandramadi.movie_booking.repository.MovieRepository;
import com.chandramadi.movie_booking.repository.ShowRepository;
import com.chandramadi.movie_booking.repository.TheatreRepository;
import com.chandramadi.movie_booking.service.ShowService;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class ShowServiceImpl implements ShowService {

    private final MovieRepository movieRepository;
    private final TheatreRepository theatreRepository;
    private final ShowRepository showRepository;

    public ShowServiceImpl(MovieRepository movieRepository, ShowRepository showRepository, TheatreRepository theatreRepository) {
        this.movieRepository = movieRepository;
        this.showRepository = showRepository;
        this.theatreRepository = theatreRepository;
    }

    @Override
    public Show createShow(UUID movieId, UUID theatreId, Show show) {
        Movie movie = movieRepository.findById(movieId)
                .orElseThrow(()->
                        new ResourceNotFoundException("Movie Not Found with Id: "+movieId)
                );

        Theatre theatre = theatreRepository.findById(theatreId)
                .orElseThrow(()->
                        new ResourceNotFoundException("Theatre Not Found with Id: "+theatreId)
                );

        show.setMovie(movie);
        show.setTheatre(theatre);

        return showRepository.save(show);
    }

    @Override
    public Show getShowById(UUID showId) {
        return showRepository.findById(showId)
                .orElseThrow(()->
                        new ResourceNotFoundException("Show Not Found with Id: "+showId)
                );
    }

}
