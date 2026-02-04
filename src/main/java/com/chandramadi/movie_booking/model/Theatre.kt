package com.chandramadi.movie_booking.model;

import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(name = "theatres")
data class Theatre (

    @Id
    @GeneratedValue
    @Column(columnDefinition = "uuid", updatable = false)
    val id: UUID? = null,

    var name: String? = null,
    var city: String? = null,
) {
    @OneToMany(mappedBy = "theatre") // theatre is declared in Show model
    var shows: MutableList<Show> = mutableListOf()

    @OneToMany(mappedBy = "theatre") // theatre is declared in seat model
    var seats: MutableList<Seat> = mutableListOf()
}
