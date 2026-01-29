package com.chandramadi.movie_booking.service;

import com.chandramadi.movie_booking.model.Theatre;

import java.util.List;
import java.util.UUID;

public interface TheatreService {

    Theatre createTheatre(Theatre theatre);

    void deleteTheatre(UUID theatreId);

    Theatre getTheatreById(UUID theatreId);

    Theatre updateTheatre(Theatre theatre);

    List<Theatre> getAllTheatre();
}
