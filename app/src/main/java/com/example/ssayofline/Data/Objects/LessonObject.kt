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
import androidx.room3.Embedded

data class LessonObject(
    val Id: Int,
    val Type: LessonType,
    val Week: Int,

    @Embedded(prefix = "building_")
    val Building: BuildingEntity,

    val IsOnline: Int,

    @Embedded(prefix = "room_")
    val Room: RoomEntity,

    @Embedded(prefix = "subGroup_")
    val SubGroup: StudentSubGroupEntity,

    @Embedded(prefix = "teacher_")
    val Teacher: LessonTeacherEntity,

    @Embedded(prefix = "time_")
    val Time: LessonTimeEntity,

    @Embedded(prefix = "discipline_")
    val Discipline: DisciplineEntity,

    val WeekDay: WeekDay,
    val Comment: String,
    val WeeklyDetail: String,

    @Embedded(prefix = "conference_")
    val Conference: ConferenceEntity
)