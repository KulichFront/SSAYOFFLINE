package com.example.ssayofline.Data.Entity.Schedules

import androidx.room3.Entity
import androidx.room3.PrimaryKey

@Entity(tableName = "disciplines")
data class DisciplineEntity (
    @PrimaryKey(autoGenerate = false)
    val Id: Int,
    val Name: String
)