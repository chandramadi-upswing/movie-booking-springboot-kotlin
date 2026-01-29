package com.chandramadi.movie_booking.controller;

import com.chandramadi.movie_booking.model.Theatre;
import com.chandramadi.movie_booking.service.TheatreService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/theatres")
public class TheatreController {

    private TheatreService theatreService;

    public TheatreController(TheatreService theatreService) {
        this.theatreService = theatreService;
    }

    @PostMapping
    public Theatre createTheatre(@RequestBody Theatre theatre) {
        return theatreService.createTheatre(theatre);
    }

    @GetMapping
    public List<Theatre> getAllTheatre() {
        return theatreService.getAllTheatre();
    }

    @GetMapping("/{theatreId}")
    public Theatre getTheatreById(@PathVariable UUID theatreId) {
        return theatreService.getTheatreById(theatreId);
    }

    @PutMapping
    public Theatre updateTheatre(@RequestBody Theatre theatre) {
        return theatreService.updateTheatre(theatre);
    }

    @DeleteMapping
    public void deleteTheatre(@PathVariable UUID theatreId) {
        theatreService.deleteTheatre(theatreId);
    }
}
