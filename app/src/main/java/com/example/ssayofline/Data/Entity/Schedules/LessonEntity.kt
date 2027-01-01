package com.example.ssayofline.Data.Entity.Schedules

import androidx.room3.Entity
import androidx.room3.ForeignKey
import androidx.room3.Index
import androidx.room3.PrimaryKey

@Entity(tableName = "lessons",
    foreignKeys =
        [
            ForeignKey(
                entity = BuildingEntity::class,
                parentColumns = ["Id"],
                childColumns = ["Building"],
                onDelete = ForeignKey.CASCADE
            ),
            ForeignKey(
                entity = RoomEntity::class,
                parentColumns = ["Id"],
                childColumns = ["Room"],
                onDelete = ForeignKey.CASCADE
            ),
            ForeignKey(
                entity = LessonTeacherEntity::class,
                parentColumns = ["Id"],
                childColumns = ["Teacher"],
                onDelete = ForeignKey.CASCADE
            ),
            ForeignKey(
                entity = StudentSubGroupEntity::class,
                parentColumns = ["Id"],
                childColumns = ["SubGroup"],
                onDelete = ForeignKey.CASCADE
            ),
            ForeignKey(
                entity = LessonTimeEntity::class,
                parentColumns = ["Id"],
                childColumns = ["Time"],
                onDelete = ForeignKey.CASCADE
            ),
            ForeignKey(
                entity = DisciplineEntity::class,
                parentColumns = ["Id"],
                childColumns = ["Discipline"],
                onDelete = ForeignKey.CASCADE
            ),
            ForeignKey(
                entity = ConferenceEntity::class,
                parentColumns = ["Id"],
                childColumns = ["Conference"],
                onDelete = ForeignKey.CASCADE
            )
        ],
    indices = [
        Index(value = ["Week"]),
        Index(value = ["WeekDay"]),
        Index(value = ["Building"]),
        Index(value = ["Room"]),
        Index(value = ["Teacher"]),
        Index(value = ["SubGroup"]),
        Index(value = ["Time"]),
        Index(value = ["Discipline"]),
        Index(value = ["Conference"])
    ]
)
data class LessonEntity(
    @PrimaryKey(autoGenerate = false)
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