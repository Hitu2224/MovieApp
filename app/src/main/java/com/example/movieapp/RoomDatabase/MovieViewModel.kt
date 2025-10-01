package com.example.movieapp.RoomDatabase

// MovieViewModel.kt
import androidx.lifecycle.ViewModel
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class MovieViewModel : ViewModel() {
    private val repository = MovieRepository()

    private val _movies = MutableLiveData<List<Movie>>()
    val movies: LiveData<List<Movie>> = _movies

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    private val _errorMessage = MutableLiveData<String?>()
    val errorMessage: LiveData<String?> = _errorMessage

    init {
        loadPopularMovies()
    }

    fun loadPopularMovies() {
        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null

            repository.getPopularMovies().fold(
                onSuccess = { movieResponse ->
                    _movies.value = movieResponse.results
                },
                onFailure = { exception ->
                    _errorMessage.value = exception.message
                }
            )

            _isLoading.value = false
        }
    }

    fun searchMovies(query: String) {
        if (query.isBlank()) {
            loadPopularMovies()
            return
        }

        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null

            repository.searchMovies(query).fold(
                onSuccess = { movieResponse ->
                    _movies.value = movieResponse.results
                },
                onFailure = { exception ->
                    _errorMessage.value = exception.message
                }
            )

            _isLoading.value = false
        }
    }

    fun loadTopRatedMovies() {
        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null

            repository.getTopRatedMovies().fold(
                onSuccess = { movieResponse ->
                    _movies.value = movieResponse.results
                },
                onFailure = { exception ->
                    _errorMessage.value = exception.message
                }
            )

            _isLoading.value = false
        }
    }
}