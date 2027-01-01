package com.example.ssayofline.Data.Objects

import com.example.ssayofline.Data.Entity.Schedules.BuildingEntity
import com.example.ssayofline.Data.Entity.Schedules.ConferenceEntity
import com.example.ssayofline.Data.Entity.Schedules.DisciplineEntity
import com.example.ssayofline.Data.Entity.Schedules.LessonTeacherEntity
import com.example.ssayofline.Data.Entity.Schedules.LessonTimeEntity
import com.example.ssayofline.Data.Entity.Schedules.LessonType
import com.example.ssayofline.Data.Entity.Schedules.RoomEntity
import com.example.ssayofline.Data.Entity.Schedules.StudentSubGroupEntity
import com.example.ssayofline.Data.Entity.Schedules.WeekDay

data class LessonObject (
    val Id: Int,
    val Type: LessonType,
    val Week: Int,
    val Building: BuildingEntity,
    val IsOnline: Int,
    val Room: RoomEntity,
    val SubGroup: StudentSubGroupEntity,
    val Teacher: LessonTeacherEntity,
    val Time: LessonTimeEntity,
    val Discipline: DisciplineEntity,
    val WeekDay: WeekDay,
    val Comment: String,
    val WeeklyDetail: String,
    val Conference: ConferenceEntity
)