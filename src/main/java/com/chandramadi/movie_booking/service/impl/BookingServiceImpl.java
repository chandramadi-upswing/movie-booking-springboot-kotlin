package com.chandramadi.movie_booking.service.impl;

import com.chandramadi.movie_booking.exception.ResourceNotFoundException;
import com.chandramadi.movie_booking.exception.SeatAlreadyExistsException;
import com.chandramadi.movie_booking.model.Booking;
import com.chandramadi.movie_booking.model.Seat;
import com.chandramadi.movie_booking.model.Show;
import com.chandramadi.movie_booking.repository.BookingRepository;
import com.chandramadi.movie_booking.repository.SeatRepository;
import com.chandramadi.movie_booking.repository.ShowRepository;
import com.chandramadi.movie_booking.service.BookingService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class BookingServiceImpl implements BookingService {

    private final ShowRepository showRepository;
    private final SeatRepository seatRepository;
    private final BookingRepository bookingRepository;

    public BookingServiceImpl(ShowRepository showRepository, SeatRepository seatRepository, BookingRepository bookingRepository) {
        this.showRepository = showRepository;
        this.seatRepository = seatRepository;
        this.bookingRepository = bookingRepository;
    }

    @Override
    public Booking bookSeat(UUID showId, UUID seatId, String userName) {
        Show show = showRepository.findById(showId)
                .orElseThrow(()->
                        new ResourceNotFoundException("Show Not Found with Id: "+showId)
                );

        Seat seat = seatRepository.findById(seatId)
                .orElseThrow(()->
                        new ResourceNotFoundException("Show Not Found with Id: "+showId)
                );

        boolean existingBooking = bookingRepository.existsByShowIdAndSeatId(showId, seatId);
        if(existingBooking) {
            throw new SeatAlreadyExistsException("Seat Already Booked for this show");
        }

        Booking booking = new Booking();
        booking.setShow(show);
        booking.setSeat(seat);
        booking.setUserName(userName);
        booking.setBookingTime(LocalDateTime.now());

        return bookingRepository.save(booking);

    }
}
