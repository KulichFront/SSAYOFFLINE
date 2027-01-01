package com.example.ssayofline.Data.Entity.Schedules

import androidx.room3.Entity
import androidx.room3.ForeignKey
import androidx.room3.Index

@Entity(tableName = "lessons",
    foreignKeys =
        [
            ForeignKey(
                entity = BuildingEntity::class,
                parentColumns = ["id"],
                childColumns = ["Building"],
                onDelete = ForeignKey.CASCADE
            ),
            ForeignKey(
                entity = RoomEntity::class,
                parentColumns = ["id"],
                childColumns = ["Room"],
                onDelete = ForeignKey.CASCADE
            ),
            ForeignKey(
                entity = LessonTeacherEntity::class,
                parentColumns = ["id"],
                childColumns = ["Teacher"],
                onDelete = ForeignKey.CASCADE
            ),
            ForeignKey(
                entity = StudentSubGroupEntity::class,
                parentColumns = ["id"],
                childColumns = ["SubGroup"],
                onDelete = ForeignKey.CASCADE
            ),
            ForeignKey(
                entity = LessonTimeEntity::class,
                parentColumns = ["id"],
                childColumns = ["Time"],
                onDelete = ForeignKey.CASCADE
            ),
            ForeignKey(
                entity = DisciplineEntity::class,
                parentColumns = ["id"],
                childColumns = ["Discipline"],
                onDelete = ForeignKey.CASCADE
            ),
            ForeignKey(
                entity = ConferenceEntity::class,
                parentColumns = ["id"],
                childColumns = ["Conference"],
                onDelete = ForeignKey.CASCADE
            )
        ],
    indices = [
        Index(value = ["Week"], unique = true),
        Index(value = ["WeekDay"], unique = false)
    ]
)
data class LessonEntity(
    val Id: Int,
    val Type: Int,
    val Week: Int,
    val Building: Int,
    val IsOnline: Int,
    val Room: Int,
    val SubGroup: Int,
    val Teacher: Int,
    val Time: Int,
    val Discipline: Int,
    val WeekDay: Int,
    val Comment: String,
    val WeeklyDetail: String,
    val Conference: Int
)