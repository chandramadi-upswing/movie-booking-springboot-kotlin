package com.chandramadi.movie_booking.exception;

public class SeatAlreadyExistsException extends RuntimeException{

    public SeatAlreadyExistsException(String message) {
        super(message);
    }

}
