package com.chandramadi.movie_booking.model;

import jakarta.persistence.*;
import java.time.LocalDateTime
import java.util.UUID

@Entity
@Table(name = "bookings")
data class Booking (

    @Id
    @GeneratedValue
    @Column(columnDefinition = "uuid", updatable = false)
    val id: UUID? = null,

    var userName: String? = null,

    var bookingTime: LocalDateTime? = null,
) {

    @ManyToOne
    @JoinColumn(name = "show_id")
    var show: Show? = null

    /**
     * This tells Hibernate:
     * Create a column called seat_id
     * Put it in the bookings table
     * Its value references Seat.id
     * */
    @OneToOne
    @JoinColumn(name = "seat_id")
    var seat: Seat? = null
}
