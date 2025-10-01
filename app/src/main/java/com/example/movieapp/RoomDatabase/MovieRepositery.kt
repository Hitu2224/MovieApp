package com.example.movieapp.RoomDatabase

// MovieRepository.kt
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class MovieRepository {
    private val apiService = ApiClient.apiService

    suspend fun getPopularMovies(page: Int = 1): Result<MovieResponse> {
        return withContext(Dispatchers.IO) {
            try {
                val response = apiService.getPopularMovies(ApiClient.API_KEY, page)
                if (response.isSuccessful) {
                    response.body()?.let { movieResponse ->
                        Result.success(movieResponse)
                    } ?: Result.failure(Exception("Empty response body"))
                } else {
                    Result.failure(Exception("API Error: ${response.code()} ${response.message()}"))
                }
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }

    suspend fun searchMovies(query: String, page: Int = 1): Result<MovieResponse> {
        return withContext(Dispatchers.IO) {
            try {
                val response = apiService.searchMovies(ApiClient.API_KEY, query, page)
                if (response.isSuccessful) {
                    response.body()?.let { movieResponse ->
                        Result.success(movieResponse)
                    } ?: Result.failure(Exception("Empty response body"))
                } else {
                    Result.failure(Exception("API Error: ${response.code()} ${response.message()}"))
                }
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }

    suspend fun getTopRatedMovies(page: Int = 1): Result<MovieResponse> {
        return withContext(Dispatchers.IO) {
            try {
                val response = apiService.getTopRatedMovies(ApiClient.API_KEY, page)
                if (response.isSuccessful) {
                    response.body()?.let { movieResponse ->
                        Result.success(movieResponse)
                    } ?: Result.failure(Exception("Empty response body"))
                } else {
                    Result.failure(Exception("API Error: ${response.code()} ${response.message()}"))
                }
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }
}