package com.chandramadi.movie_booking.service.impl;

import com.chandramadi.movie_booking.exception.ResourceNotFoundException;
import com.chandramadi.movie_booking.exception.SeatAlreadyExistsException;
import com.chandramadi.movie_booking.model.Seat;
import com.chandramadi.movie_booking.model.Theatre;
import com.chandramadi.movie_booking.repository.SeatRepository;
import com.chandramadi.movie_booking.repository.TheatreRepository;
import com.chandramadi.movie_booking.service.SeatService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class SeatServiceImpl implements SeatService{

    private TheatreRepository theatreRepository;
    private SeatRepository seatRepository;

    public SeatServiceImpl(TheatreRepository theatreRepository, SeatRepository seatRepository) {
        this.seatRepository = seatRepository;
        this.theatreRepository = theatreRepository;
    }

    // Create a seat for a theatre
    @Override
    public Seat createSeat(UUID theatreId, Seat seat) {
        // Check if theatre exists
        Theatre theatre = theatreRepository.findById(theatreId)
                .orElseThrow(()->
                        new ResourceNotFoundException("Theatre Not Found: "+theatreId)
                );

        // prevent duplicate seat numbers in same theatre
        seatRepository.findByTheatreIdAndSeatNumber(theatreId, seat.getSeatNumber())
                .ifPresent(existing -> {
                    throw new SeatAlreadyExistsException("Seat Already exists in theatre");
                });

        //
        seat.setTheatre(theatre);
        seat.setStatus("AVAILABLE");

        return seatRepository.save(seat);
    }

    // Get all seats of a theatre
    @Override
    public List<Seat> getSeatByTheatre(UUID theatreId) {

        if(!theatreRepository.existsById(theatreId)) {
            throw new ResourceNotFoundException("Theatre Not Found "+theatreId);
        }

        return seatRepository.findByTheatreId(theatreId);
    }

    // Update seat status (BOOKED / AVAILABLE)
    @Override
    public Seat updateSeatStatus(UUID seatId, String status) {

        Seat seat = seatRepository.findById(seatId)
                .orElseThrow(()->
                        new ResourceNotFoundException("Seat Not Found")
                );

        seat.setStatus(status);

        return seatRepository.save(seat);
    }

    // Delete a seat
    @Override
    public void deleteSeat(UUID seatId) {
        if(!seatRepository.existsById(seatId)) {
            throw new ResourceNotFoundException("Seat Not Found");
        }

        seatRepository.deleteById(seatId);
    }
}
