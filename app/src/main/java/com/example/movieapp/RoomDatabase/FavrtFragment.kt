// File 4: FavrtFragment.kt
package com.example.movieapp.RoomDatabase

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.movieapp.databinding.FragmentFavrtBinding
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class FavrtFragment : Fragment() {

    private var _binding: FragmentFavrtBinding? = null
    private val binding get() = _binding!!
    private lateinit var favAdapter: FavAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFavrtBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView()
        loadFavoriteMovies()
    }

    private fun setupRecyclerView() {
        favAdapter = FavAdapter(
            context = requireContext(),
            favoriteMovies = emptyList()
        ) { movieToRemove ->
            removeFromFavorites(movieToRemove)
        }

        binding.recyclerView.apply {
            layoutManager = GridLayoutManager(requireContext(),2)
            adapter = favAdapter
        }
    }

    private fun loadFavoriteMovies() {
        lifecycleScope.launch(Dispatchers.IO) {
            try {
                val favList = AppDatabase.getDatabase(requireContext()).favDao().getAllFav()
                withContext(Dispatchers.Main) {
                    if (favList.isEmpty()) {
                        binding.layoutEmpty.visibility = View.VISIBLE
                        binding.recyclerView.visibility = View.GONE
                    } else {
                        binding.layoutEmpty.visibility = View.GONE
                        binding.recyclerView.visibility = View.VISIBLE
                        favAdapter.updateFavorites(favList)
                    }
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    Toast.makeText(requireContext(), "Error loading favorites: ${e.message}", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    private fun removeFromFavorites(movie: MovieEntitie) {
        lifecycleScope.launch(Dispatchers.IO) {
            try {
                AppDatabase.getDatabase(requireContext()).favDao().removeFav(movie)
                withContext(Dispatchers.Main) {
                    Toast.makeText(requireContext(), "${movie.title} removed from favorites", Toast.LENGTH_SHORT).show()
                    loadFavoriteMovies() // Refresh the list
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    Toast.makeText(requireContext(), "Error removing from favorites", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    override fun onResume() {
        super.onResume()
        loadFavoriteMovies() // Refresh when fragment becomes visible
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}