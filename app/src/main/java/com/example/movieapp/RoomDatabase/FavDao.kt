// File 2: FavDao.kt
package com.example.movieapp.RoomDatabase

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface FavDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addToFav(movieEntitie: MovieEntitie)

    @Query("SELECT * FROM movie")
    suspend fun getAllFav(): List<MovieEntitie>

    @Delete
    suspend fun removeFav(movieEntitie: MovieEntitie)
}