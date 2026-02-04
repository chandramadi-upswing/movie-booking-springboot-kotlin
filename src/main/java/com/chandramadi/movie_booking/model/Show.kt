package com.chandramadi.movie_booking.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "shows")
data class Show (

    @Id
    @GeneratedValue
    @Column(columnDefinition = "uuid", updatable = false) // updatable makes UUID immutable
    val id: UUID? = null,

    val showTime: LocalDateTime? = null,
    val price: Double? = null,
) {
    @ManyToOne
    @JoinColumn(name = "movie_id")
    var movie: Movie? = null

    @ManyToOne
    @JoinColumn(name = "theatre_id")
    var theatre: Theatre? = null

    // MutableList is part of kotlin.collections.* and it is imported by default
    @OneToMany(mappedBy = "show")
    val bookings: MutableList<Booking> = mutableListOf()
}