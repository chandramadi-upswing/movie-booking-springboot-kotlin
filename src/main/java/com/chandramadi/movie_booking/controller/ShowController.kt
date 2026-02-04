package com.chandramadi.movie_booking.controller

import com.chandramadi.movie_booking.model.Show
import com.chandramadi.movie_booking.service.ShowService
import org.springframework.web.bind.annotation.*

import java.util.UUID

@RestController
@RequestMapping("/shows")
class ShowController(private val showService: ShowService) {

    // Add shows into showRepository
    @PostMapping("/movie/{movieId}/theatre/{theatreId}")
    fun createShow(
        @PathVariable movieId: UUID,
        @PathVariable theatreId: UUID,
        @RequestBody show: Show
    ): Show {
        return showService.createShow(movieId, theatreId, show);
    }

    // Get shows by show Id
    @GetMapping("/{showId}")
    fun getShowById(@PathVariable showId: UUID): Show {
        return showService.getShowById(showId)
    }
}
