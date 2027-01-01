package com.example.ssayofline.Data.Entity.Schedules

import androidx.room3.Entity
import androidx.room3.PrimaryKey

@Entity(tableName = "conferences")
data class ConferenceEntity (
    @PrimaryKey(autoGenerate = false)
    val Id : Int,
    val Url: String
)