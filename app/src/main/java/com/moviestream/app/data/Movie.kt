package com.moviestream.app.data

data class Movie(
    val id: Int,
    val title: String,
    val description: String,
    val thumbnailUrl: String,
    val videoUrl: String,
    val duration: String,
    val rating: Float,
    val genre: String,
    val releaseYear: Int
)
