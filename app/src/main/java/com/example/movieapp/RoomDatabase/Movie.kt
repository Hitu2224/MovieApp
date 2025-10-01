package com.example.movieapp.RoomDatabase

data class Movie(
    val id: Int,
    val title: String,
    val overview: String,
    val poster_path: String?,
    val backdrop_path: String?,
    val release_date: String?,
    val vote_average: Double,
    val vote_count: Int,
    val popularity: Double
) {
    fun getPosterUrl(): String {
        return if (poster_path != null) {
            "https://image.tmdb.org/t/p/w500$poster_path"
        } else {
            ""
        }
    }

    fun getBackdropUrl(): String {
        return if (backdrop_path != null) {
            "https://image.tmdb.org/t/p/w780$backdrop_path"
        } else {
            ""
        }
    }

    fun getReleaseYear(): String {
        return if (release_date != null && release_date.isNotEmpty()) {
            release_date.substring(0, 4)
        } else {
            "N/A"
        }
    }
}
