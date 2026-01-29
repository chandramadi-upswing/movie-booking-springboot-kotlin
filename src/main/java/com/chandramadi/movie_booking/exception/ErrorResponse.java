package com.chandramadi.movie_booking.exception;

import java.time.LocalDateTime;

public class ErrorResponse {
    private String message;
    private String status;
    private LocalDateTime timeStamp;

    public ErrorResponse(String message, LocalDateTime timeStamp, String status) {
        this.message = message;
        this.timeStamp = timeStamp;
        this.status = status;
    }
}
