// File 5: MovieAdapter.kt - Fixed
package com.example.movieapp.RoomDatabase

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.bitmap.CenterCrop
import com.bumptech.glide.load.resource.bitmap.RoundedCorners
import com.example.movieapp.R
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MovieAdapter(
    private var movies: List<Movie> = emptyList(),
    private val onMovieClick: (Movie) -> Unit
) : RecyclerView.Adapter<MovieAdapter.MovieViewHolder>() {

    fun updateMovies(newMovies: List<Movie>) {
        movies = newMovies
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MovieViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.movie_item, parent, false)
        return MovieViewHolder(view)
    }

    override fun onBindViewHolder(holder: MovieViewHolder, position: Int) {
        holder.bind(movies[position])
    }

    override fun getItemCount(): Int = movies.size

    inner class MovieViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val posterImageView: ImageView = itemView.findViewById(R.id.ivMoviePoster)
        private val titleTextView: TextView = itemView.findViewById(R.id.tvMovieTitle)
        private val ratingTextView: TextView = itemView.findViewById(R.id.tvMovieRating)
        private val yearTextView: TextView = itemView.findViewById(R.id.tvMovieYear)
        private val overviewTextView: TextView = itemView.findViewById(R.id.tvMovieOverview)
        private val favButton: ImageView = itemView.findViewById(R.id.favbutton)

        fun bind(movie: Movie) {
            titleTextView.text = movie.title
            ratingTextView.text = String.format("⭐ %.1f", movie.vote_average)
            yearTextView.text = movie.getReleaseYear()
            overviewTextView.text = movie.overview

            // Load movie poster using Glide
            Glide.with(itemView.context)
                .load(movie.getPosterUrl())
                .placeholder(R.drawable.poster)
                .error(R.drawable.poster)
                .transform(CenterCrop(), RoundedCorners(16))
                .into(posterImageView)

            // Favorite Button Click - FIXED
            favButton.setOnClickListener {
                val favMovie = MovieEntitie(
                    id = movie.id,
                    title = movie.title,
                    poster = movie.poster_path ?: ""
                )

                CoroutineScope(Dispatchers.IO).launch {
                    try {
                        AppDatabase.getDatabase(itemView.context).favDao().addToFav(favMovie)

                        withContext(Dispatchers.Main) {
                            Toast.makeText(
                                itemView.context,
                                "${movie.title} added to favorites",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    } catch (e: Exception) {
                        withContext(Dispatchers.Main) {
                            Toast.makeText(
                                itemView.context,
                                "Error adding to favorites: ${e.message}",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    }
                }
            }

            itemView.setOnClickListener {
                onMovieClick(movie)
            }
        }
    }
}