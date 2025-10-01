package com.example.movieapp.RoomDatabase

import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName = "movie")
class MovieEntitie (
    @PrimaryKey(autoGenerate = true)
    val id:Int,
    val poster:String,
    val title:String

)