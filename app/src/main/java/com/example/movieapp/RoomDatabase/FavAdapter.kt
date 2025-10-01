// File 3: FavAdapter.kt
package com.example.movieapp.RoomDatabase

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.movieapp.R
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class FavAdapter(
    private val context: Context,
    private var favoriteMovies: List<MovieEntitie>,
    private val onRemoveClick: (MovieEntitie) -> Unit
) : RecyclerView.Adapter<FavAdapter.FavViewHolder>() {

    fun updateFavorites(newList: List<MovieEntitie>) {
        favoriteMovies = newList
        notifyDataSetChanged()
    }

    inner class FavViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvMovieTitle: TextView = itemView.findViewById(R.id.tvMovieTitle)
        val tvMoviePoster: ImageView = itemView.findViewById(R.id.ivMoviePoster)
        val removeButton: ImageView = itemView.findViewById(R.id.btnRemove)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FavViewHolder {
        val view = LayoutInflater.from(context).inflate(R.layout.favitem, parent, false)
        return FavViewHolder(view)
    }

    override fun onBindViewHolder(holder: FavViewHolder, position: Int) {
        val movie = favoriteMovies[position]

        holder.tvMovieTitle.text = movie.title

        // Load poster image
        Glide.with(context)
            .load("https://image.tmdb.org/t/p/w500${movie.poster}")
            .placeholder(R.drawable.poster)
            .error(R.drawable.poster)
            .into(holder.tvMoviePoster)

        // Remove from favorites button
        holder.removeButton.setOnClickListener {
            onRemoveClick(movie)
        }
    }

    override fun getItemCount(): Int = favoriteMovies.size
}