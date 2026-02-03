package com.chandramadi.movie_booking.service;

import com.chandramadi.movie_booking.model.Show;

import java.util.UUID;

public interface ShowService {

    Show createShow(UUID movieId, UUID theatreId, Show show);

    Show getShowById(UUID showId);

}
