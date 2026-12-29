package com.example.ssayofline.Data.Entity.Schedules

enum class LessonType(val id: Int) {
    Lecture(1),
    LABORATORY(2),
    Practice(3);

    companion object{
        fun fromId(id:Int?): LessonType?{
            return  entries.find { it.id == id }
        }
    }
}