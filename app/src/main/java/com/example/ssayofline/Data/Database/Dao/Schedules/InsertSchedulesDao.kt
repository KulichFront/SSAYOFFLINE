package com.example.ssayofline.Data.Database.Dao.Schedules

import androidx.room3.Dao
import androidx.room3.Insert
import androidx.room3.OnConflictStrategy
import com.example.ssayofline.Data.Entity.Schedules.BuildingEntity
import com.example.ssayofline.Data.Entity.Schedules.ConferenceEntity
import com.example.ssayofline.Data.Entity.Schedules.DisciplineEntity
import com.example.ssayofline.Data.Entity.Schedules.LessonEntity
import com.example.ssayofline.Data.Entity.Schedules.LessonTeacherEntity
import com.example.ssayofline.Data.Entity.Schedules.LessonTimeEntity
import com.example.ssayofline.Data.Entity.Schedules.RoomEntity
import com.example.ssayofline.Data.Entity.Schedules.StudentSubGroupEntity


@Dao
interface InsertSchedulesDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun InsertLesson(lessons: List<LessonEntity>): List<Long>
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun InsertBuilding(buildings: List<BuildingEntity>): List<Long>
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun InsertConference(buildings: List<ConferenceEntity>): List<Long>
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun InsertDiscipline(buildings: List<DisciplineEntity>): List<Long>
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun InsertLessonTeacher(buildings: List<LessonTeacherEntity>): List<Long>
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun InsertLessonTime(buildings: List<LessonTimeEntity>): List<Long>
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun InsertRoom(buildings: List<RoomEntity>): List<Long>
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun InsertStudentGroup(buildings: List<StudentSubGroupEntity>): List<Long>
}