package com.example.ssayofline.Data.Entity.Schedules

data class LessonEntity(
    val id: Int,
    val Type: LessonType,
    val Week: LessonWeek,
    val SubGroup: String,
    val Teacher: LessonTeacher,
    val BeginTime: String,
    val EndTime: String,
    val Discipline: Discipline,
    val WeekDay: WeekDay,
    val Comment: String,
    val WeeklyDetail: String,
    val Conference: Conference?
)