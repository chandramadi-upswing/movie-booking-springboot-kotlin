package com.chandramadi.movie_booking.exception

import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.ControllerAdvice
import org.springframework.web.bind.annotation.ExceptionHandler

import java.time.LocalDateTime

@ControllerAdvice
class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException::class)
    fun handleNotFound(exception: ResourceNotFoundException): ResponseEntity<ErrorResponse> {
        return ResponseEntity(
            ErrorResponse(
                message = exception.message,
                status = HttpStatus.NOT_FOUND.toString(),
                timeStamp = LocalDateTime.now()
            ),
            HttpStatus.NOT_FOUND
        )
    }

    @ExceptionHandler(ResourceAlreadyExistsException::class, SeatAlreadyExistsException::class)
    fun handleAlreadyExists(exception: ResourceAlreadyExistsException): ResponseEntity<ErrorResponse> {
        return ResponseEntity(
            ErrorResponse(
                message = exception.message,
                timeStamp = LocalDateTime.now(),
                status = HttpStatus.FOUND.toString()
            ),
            HttpStatus.NOT_FOUND
        )
    }

}