package com.chandramadi.movie_booking.model;

import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(name = "seats")
data class Seat (

    @Id
    @GeneratedValue
    @Column(columnDefinition = "uuid", updatable = false)
    val id: UUID? = null,

    var seatNumber: String? = null,
    var status: String? = null,
) {

    @ManyToOne
    @JoinColumn(name = "theatre_id")
    var theatre: Theatre? = null

}
