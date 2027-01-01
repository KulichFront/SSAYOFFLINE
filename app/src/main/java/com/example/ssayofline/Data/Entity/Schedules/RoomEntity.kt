package com.example.ssayofline.Data.Entity.Schedules

import androidx.room3.Entity
import androidx.room3.PrimaryKey

@Entity(tableName = "rooms")
data class RoomEntity (
    @PrimaryKey(autoGenerate = false)
    val Id: Int,
    val Name: String
)