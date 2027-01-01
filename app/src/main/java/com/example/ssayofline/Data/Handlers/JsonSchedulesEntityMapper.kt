package com.example.ssayofline.Data.Handlers

import com.example.ssayofline.Data.Database.Dao.Schedules.SchedulesDao
import com.example.ssayofline.Data.Entity.Schedules.LessonEntity
import com.google.gson.JsonElement

fun JsonSchedulesEntityMapper(
    SchedulesDao: SchedulesDao,
    lessonJson: JsonElement?
) {
    if (lessonJson == null) return
    val ScheduleHandler = ScheduleEntitiesHandler(SchedulesDao)

    val lessonJsonObject = lessonJson.asJsonObject

    val lessons = lessonJsonObject["lessons"].asJsonArray

    lessons?.forEach { lessonElement ->

        val lesson = lessonElement.asJsonObject
        ScheduleHandler



        /*val newLesson = LessonEntity(
            Id = lesson["id"].asInt,
            Type = LessonType.fromId(lesson["type"]?.asJsonObject["id"]?.asInt),
            Week = ,
            SubGroup = ,
            Teacher = ,
            BeginTime = ,
            EndTime = ,
            Discipline = ,
            WeekDay = ,
            Comment = ,
            WeeklyDetail = ,
            Conference =
        )*/
    }

    ScheduleHandler.saveData()
}