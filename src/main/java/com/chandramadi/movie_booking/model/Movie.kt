package com.chandramadi.movie_booking.model

import jakarta.persistence.*
import java.util.UUID

@Entity
@Table(name = "movies")
data class Movie(
    @Id
    @GeneratedValue
    @Column(columnDefinition = "uuid", updatable = false)
    val id: UUID? = null,

    var title: String? = null,
    var genre: String? = null,
    var language: String? = null,
    var durationMinutes: Int? = null
) {

    // Properties placed inside {} are excluded from auto-generated equals(), hashCode(), and toString() methods.
    // It prevents "Circular References"
    //  mappedBy refers to the field name "movie" in the Show entity.
    @OneToMany(mappedBy = "movie")
    var shows: MutableList<Show> = mutableListOf()

}
