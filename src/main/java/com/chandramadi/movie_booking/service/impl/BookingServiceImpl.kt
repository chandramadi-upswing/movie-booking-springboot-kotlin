package com.chandramadi.movie_booking.service.impl;

import com.chandramadi.movie_booking.exception.ResourceNotFoundException;
import com.chandramadi.movie_booking.exception.SeatAlreadyExistsException;
import com.chandramadi.movie_booking.model.Booking;
import com.chandramadi.movie_booking.model.Seat;
import com.chandramadi.movie_booking.model.Show;
import com.chandramadi.movie_booking.repository.BookingRepository;
import com.chandramadi.movie_booking.repository.MovieRepository
import com.chandramadi.movie_booking.repository.SeatRepository;
import com.chandramadi.movie_booking.repository.ShowRepository;
import com.chandramadi.movie_booking.service.BookingService;
import jdk.internal.util.StaticProperty.userName
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
class BookingServiceImpl(
    private val bookingRepository: BookingRepository,
    private val seatRepository: SeatRepository,
    private val showRepository: ShowRepository
): BookingService {

    override fun bookSeat(showId: UUID, seatId: UUID, userName: String): Booking {
        val show: Show = showRepository.findById(showId)
            .orElseThrow{
                ResourceNotFoundException("Show not found with id: $showId")
            }

        val seat: Seat = seatRepository.findById(seatId)
            .orElseThrow{
                throw ResourceNotFoundException("Seat not found with id: $seatId")
            }

        val existingBooking: Boolean = bookingRepository.existsByShowIdAndSeatId(showId, seatId)
        if(existingBooking) {
            throw SeatAlreadyExistsException("Seat already exists with id: $seatId")
        }

        val booking: Booking = Booking()
        booking.show = show
        booking.seat = seat
        booking.userName = userName
        booking.bookingTime = LocalDateTime.now()

        return bookingRepository.save(booking)
    }

}
