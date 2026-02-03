package com.chandramadi.movie_booking.service.impl;

import com.chandramadi.movie_booking.exception.ResourceAlreadyExistsException;
import com.chandramadi.movie_booking.exception.ResourceNotFoundException;
import com.chandramadi.movie_booking.model.Theatre;
import com.chandramadi.movie_booking.repository.TheatreRepository;
import com.chandramadi.movie_booking.service.TheatreService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class TheatreServiceImpl implements TheatreService {

    private TheatreRepository theatreRepository;

    public TheatreServiceImpl(TheatreRepository theatreRepository) {
        this.theatreRepository = theatreRepository;
    }

    // Before adding new theatre check if it already exists
    @Override
    public Theatre createTheatre(Theatre theatre) {
        boolean result = theatreRepository.existsByNameAndCity(
                theatre.getName(),
                theatre.getCity()
        );

        if(result) {
            throw new ResourceAlreadyExistsException("Theatre Already exists");
        };

        return theatreRepository.save(theatre);
    }

    @Override
    public void deleteTheatre(UUID theatreId){
        Theatre theatre = getTheatreById(theatreId);
        theatreRepository.delete(theatre);
    }

    @Override
    public Theatre getTheatreById(UUID theatreId) {
        return theatreRepository.findById(theatreId)
                .orElseThrow(()->
                    new ResourceNotFoundException("Theatre Not found: "+theatreId)
                );
    }

    @Override
    public Theatre updateTheatre(Theatre theatre) {
        Theatre existingTheatre = theatreRepository.findByNameAndCity(
                theatre.getName(),
                theatre.getCity()
        ).orElseThrow(()->
            new ResourceNotFoundException("Theatre Not Found: ")
        );

        existingTheatre.setName(theatre.getName());
        existingTheatre.setCity(theatre.getCity());

        return theatreRepository.save(existingTheatre);
    }

    @Override
    public List<Theatre> getAllTheatre() {
        return theatreRepository.findAll();
    }
}
