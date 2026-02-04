package com.chandramadi.movie_booking.controller

import com.chandramadi.movie_booking.model.Theatre
import com.chandramadi.movie_booking.service.TheatreService
import org.springframework.web.bind.annotation.*
import java.util.UUID

@RestController
@RequestMapping("/theatres")
// Primary constructor handles dependency injection and declaration in one line
class TheatreController(private val theatreService: TheatreService) {

    // Create a theatre
    @PostMapping
    fun createTheatre(@RequestBody theatre: Theatre): Theatre =
        theatreService.createTheatre(theatre)

    // Get all available theatres
    @GetMapping
    fun getAllTheatre(): List<Theatre> =
        theatreService.getAllTheatre()

    // Get theatre by its id
    @GetMapping("/{theatreId}")
    fun getTheatreById(@PathVariable theatreId: UUID): Theatre =
        theatreService.getTheatreById(theatreId)

    // Update theatre
    @PutMapping
    fun updateTheatre(@RequestBody theatre: Theatre): Theatre =
        theatreService.updateTheatre(theatre)

    // Delete a theatre
    @DeleteMapping("/{theatreId}") // Added the missing path variable in the mapping
    fun deleteTheatre(@PathVariable theatreId: UUID) {
        theatreService.deleteTheatre(theatreId)
    }
}