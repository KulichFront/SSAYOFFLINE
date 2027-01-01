package com.example.ssayofline.Data.Entity.Schedules

import androidx.room3.Entity
import androidx.room3.PrimaryKey

@Entity(tableName = "studentSubGroups")
data class StudentSubGroupEntity (
    @PrimaryKey(autoGenerate = false)
    val Id: Int
)