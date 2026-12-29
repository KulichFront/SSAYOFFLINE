package com.example.ssayofline.Data.Entity.Schedules

data class LessonEntity(
    val Id: Int,
    val Type: LessonType?,
    val Week: Int,
    val Building: BuildingEntity,
    val IsOnline: Int,
    val Room: RoomEntity,
    val SubGroup: String,
    val Teacher: LessonTeacherEntity,
    val Time: LessonTimeEntity,
    val Discipline: DisciplineEntity,
    val WeekDay: WeekDay,
    val Comment: String,
    val WeeklyDetail: String,
    val Conference: ConferenceEntity?
)