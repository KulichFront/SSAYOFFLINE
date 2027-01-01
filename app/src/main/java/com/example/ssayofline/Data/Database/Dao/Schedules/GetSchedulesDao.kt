package com.example.ssayofline.Data.Database.Dao.Schedules

import androidx.room3.Dao
import androidx.room3.Query
import com.example.ssayofline.Data.Objects.LessonObject

@Dao
interface GetSchedulesDao {
    @Query("""
       SELECT
        lessons.Id,
        lessons.Type,
        lessons.Week,
        lessons.IsOnline,
        lessons.WeekDay,
        lessons.Comment,
        lessons.WeeklyDetail,
    
        buildings.Id AS building_Id,
        buildings.Name AS building_Name,
    
        rooms.Id AS room_Id,
        rooms.Name AS room_Name,
    
        studentSubGroups.Id AS subGroup_Id,
    
        lessonTeachers.Id AS teacher_Id,
        lessonTeachers.Name AS teacher_Name,
        lessonTeachers.State AS teacher_State,
    
        lessonTimes.Id AS time_Id,
        lessonTimes.Name AS time_Name,
        lessonTimes.beginTime AS time_beginTime,
        lessonTimes.endTime AS time_endTime,
    
        disciplines.Id AS discipline_Id,
        disciplines.Name AS discipline_Name,
    
        conferences.Id AS conference_Id,
        conferences.Url AS conference_Url
    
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
        
        WHERE lessons.Week = :week
        AND lessons.WeekDay = :weekday
    """)
    fun getLessonObjectForWeekWeekday(week:Int,weekday: Int): List<LessonObject>

    @Query("""
       SELECT
        lessons.Id,
        lessons.Type,
        lessons.Week,
        lessons.IsOnline,
        lessons.WeekDay,
        lessons.Comment,
        lessons.WeeklyDetail,
    
        buildings.Id AS building_Id,
        buildings.Name AS building_Name,
    
        rooms.Id AS room_Id,
        rooms.Name AS room_Name,
    
        studentSubGroups.Id AS subGroup_Id,
    
        lessonTeachers.Id AS teacher_Id,
        lessonTeachers.Name AS teacher_Name,
        lessonTeachers.State AS teacher_State,
    
        lessonTimes.Id AS time_Id,
        lessonTimes.Name AS time_Name,
        lessonTimes.beginTime AS time_beginTime,
        lessonTimes.endTime AS time_endTime,
    
        disciplines.Id AS discipline_Id,
        disciplines.Name AS discipline_Name,
    
        conferences.Id AS conference_Id,
        conferences.Url AS conference_Url
    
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
        
        WHERE lessons.Week = :week
    """)
    fun getLessonObjectForWeek(week:Int): List<LessonObject>
}