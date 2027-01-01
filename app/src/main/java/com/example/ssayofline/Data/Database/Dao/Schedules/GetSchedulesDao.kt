package com.example.ssayofline.Data.Database.Dao.Schedules

import androidx.room3.Dao
import androidx.room3.Query
import com.example.ssayofline.Data.Objects.LessonObject

@Dao
interface GetSchedulesDao {
    @Query("""
        SELECT * 
        FROM lessons
        LEFT JOIN buildings
            ON lessons.Building = buildings.Id
        LEFT JOIN conferences
            ON lessons.Conference = conferences.Id
        LEFT JOIN disciplines
            ON lessons.Discipline = disciplines.Id
        LEFT JOIN lessonTeachers
            ON lessons.Teacher = lessonTeachers.Id
        LEFT JOIN lessonTimes
            ON lessons.Time = lessonTimes.Id
        LEFT JOIN rooms
            ON lessons.Room = rooms.Id
        LEFT JOIN studentSubGroups
            ON lessons.SubGroup = studentSubGroups.Id
        WHERE Week = week AND WeekDay = weekday
    """)
    fun getLessonObjectForWeekWeekday(week:Int,weekday: Int): List<LessonObject>

    @Query("""
        SELECT * 
        FROM lessons
        LEFT JOIN buildings
            ON lessons.Building = buildings.Id
        LEFT JOIN conferences
            ON lessons.Conference = conferences.Id
        LEFT JOIN disciplines
            ON lessons.Discipline = disciplines.Id
        LEFT JOIN lessonTeachers
            ON lessons.Teacher = lessonTeachers.Id
        LEFT JOIN lessonTimes
            ON lessons.Time = lessonTimes.Id
        LEFT JOIN rooms
            ON lessons.Room = rooms.Id
        LEFT JOIN studentSubGroups
            ON lessons.SubGroup = studentSubGroups.Id
        WHERE Week = week 
    """)
    fun getLessonObjectForWeek(week:Int): List<LessonObject>
}