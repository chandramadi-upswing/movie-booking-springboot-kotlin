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
class ShowServiceImpl(
    private val movieRepository: MovieRepository,
    private val showRepository: ShowRepository,
    private val theatreRepository: TheatreRepository
): ShowService {

    override fun createShow(movieId: UUID, theatreId: UUID, show: Show): Show {
        val movie: Movie = movieRepository.findById(movieId)
            .orElseThrow {
                ResourceNotFoundException("Movie with id $movieId not found")
            }

        val theatre: Theatre = theatreRepository.findById(theatreId)
            .orElseThrow{
                ResourceNotFoundException("Theatre with id $theatreId not found")
            }

        show.movie = movie
        show.theatre = theatre

        return showRepository.save(show)
    }

    override fun getShowById(showId: UUID): Show {
        return showRepository.findById(showId)
            .orElseThrow {
                ResourceNotFoundException ("Show Not Found with Id: $showId")
            }
    }

}
