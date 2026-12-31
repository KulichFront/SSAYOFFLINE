package com.example.ssayofline.Data.Handlers

import com.example.ssayofline.Data.Entity.Schedules.LessonEntity
import com.google.gson.JsonElement

fun JsonSchedulesEntityMapper(
    lessonJson: JsonElement?
) {
    if (lessonJson == null) return
    var lessonsObjectsArray = mutableListOf<LessonEntity>()

    val lessonJsonObject = lessonJson.asJsonObject

    val lessons = lessonJsonObject["lessons"].asJsonArray

    lessons?.forEach { lessonElement ->

        val lesson = lessonElement.asJsonObject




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
}