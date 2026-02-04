// ErrorResponse DTO

package com.chandramadi.movie_booking.exception;

import java.time.LocalDateTime;

class ErrorResponse (
    var  message: String?,
    var  status: String,
    var timeStamp: LocalDateTime

)
