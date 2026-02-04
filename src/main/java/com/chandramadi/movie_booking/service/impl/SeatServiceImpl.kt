package com.chandramadi.movie_booking.service.impl

import com.chandramadi.movie_booking.exception.ResourceNotFoundException
import com.chandramadi.movie_booking.exception.SeatAlreadyExistsException
import com.chandramadi.movie_booking.model.Seat
import com.chandramadi.movie_booking.model.Theatre
import com.chandramadi.movie_booking.repository.SeatRepository
import com.chandramadi.movie_booking.repository.TheatreRepository
import com.chandramadi.movie_booking.service.SeatService
import org.springframework.stereotype.Service

import java.util.UUID

@Service
class SeatServiceImpl(
    private val theatreRepository: TheatreRepository,
    private val seatRepository: SeatRepository
): SeatService {

    // Create a seat for a theatre
    override fun createSeat(theatreId: UUID, seat: Seat): Seat {
        // check if theatre exists
        val theatre: Theatre = theatreRepository.findById(theatreId)
            .orElseThrow{
                ResourceNotFoundException("Theatre Not Found: "+theatreId)
            }

        // Prevent duplicate seat numbers in same theatre
        seatRepository.findByTheatreIdAndSeatNumber(theatreId, seat.seatNumber ?: "")?.let {
            throw SeatAlreadyExistsException("Seat Already exists in theatre")
        }

        // save theatre an status
        // Map values
        seat.theatre = theatre
        seat.status = "AVAILABLE"

        return seatRepository.save(seat)
    }

    // Get all seats of a theatre
    override fun getSeatByTheatre(theatreId: UUID): List<Seat>{
        if(!theatreRepository.existsById(theatreId)){
            throw ResourceNotFoundException("Theatre Not Found: $theatreId")
        }

        return seatRepository.findByTheatreId(theatreId)
    }

    // Update seat status (BOOKED / AVAILABLE)
    override fun updateSeatStatus(seatId: UUID, status: String): Seat {
        val seat: Seat = seatRepository.findById(seatId)
            .orElseThrow{
                ResourceNotFoundException("Seat Not Found: $seatId")
            }

        seat.status = status
        return seatRepository.save(seat)
    }

    // Delete a seat
    override fun deleteSeat(seatId: UUID) {
        if(!theatreRepository.existsById(seatId)){
            throw ResourceNotFoundException("Seat Not Found: $seatId")
        }

        seatRepository.deleteById(seatId)
    }

}