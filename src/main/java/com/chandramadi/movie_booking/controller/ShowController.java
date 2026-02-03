package com.chandramadi.movie_booking.controller;

import com.chandramadi.movie_booking.model.Show;
import com.chandramadi.movie_booking.service.MovieService;
import com.chandramadi.movie_booking.service.ShowService;
import jakarta.persistence.GeneratedValue;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/shows")
public class ShowController {

    private final ShowService showService;

    public ShowController(ShowService showService) {
        this.showService = showService;
    }

    // Add shows into showRepository
    @PostMapping("/movie/{movieId}/theatre/{theatreId}")
    public Show createShow(
            @PathVariable UUID movieId,
            @PathVariable UUID theatreId,
            @RequestBody Show show
            ) {

        return showService.createShow(movieId, theatreId, show);
    }

    // Get shows by show Id
    @GetMapping("/{showId}")
    public Show getShowById(@PathVariable UUID showId) {
        return showService.getShowById(showId);
    }
}
