package com.example.ssayofline.Data.Entity.Schedules

import androidx.room3.Entity
import androidx.room3.PrimaryKey

@Entity(tableName = "lessonTimes")
data class LessonTimeEntity (
    @PrimaryKey(autoGenerate = false)
    val Id: Int,
    val Name: String,
    val beginTime: String,
    val endTime: String
)