package com.example.ssayofline.Data.Handlers

import androidx.room3.Transaction
import com.example.ssayofline.Data.Database.Dao.Schedules.SchedulesDao
import com.example.ssayofline.Data.Entity.Schedules.BuildingEntity
import com.example.ssayofline.Data.Entity.Schedules.ConferenceEntity
import com.example.ssayofline.Data.Entity.Schedules.DisciplineEntity
import com.example.ssayofline.Data.Entity.Schedules.LessonEntity
import com.example.ssayofline.Data.Entity.Schedules.LessonTeacherEntity
import com.example.ssayofline.Data.Entity.Schedules.LessonTimeEntity
import com.example.ssayofline.Data.Entity.Schedules.RoomEntity
import com.example.ssayofline.Data.Entity.Schedules.StudentSubGroupEntity

class ScheduleEntitiesHandler(
    private val schedulesDao: SchedulesDao
) {
    private var _buildingAppendList:        MutableMap<Int, BuildingEntity> = mutableMapOf<Int, BuildingEntity>()
    private var _conferenceAppendList:      MutableMap<Int, ConferenceEntity>  = mutableMapOf<Int, ConferenceEntity>()
    private var _disciplineAppendList:      MutableMap<Int, DisciplineEntity> = mutableMapOf<Int, DisciplineEntity>()
    private var _lessonAppendList:          MutableMap<Int, LessonEntity> = mutableMapOf<Int, LessonEntity>()
    private var _lessonTeacherAppendList:   MutableMap<Int, LessonTeacherEntity> = mutableMapOf<Int, LessonTeacherEntity>()
    private var _lessonTimeAppendList:      MutableMap<Int, LessonTimeEntity> = mutableMapOf<Int, LessonTimeEntity>()
    private var _roomAppendList:            MutableMap<Int, RoomEntity> = mutableMapOf<Int, RoomEntity>()
    private var _studentAppendList:         MutableMap<Int, StudentSubGroupEntity> = mutableMapOf<Int, StudentSubGroupEntity>()

    fun append(entity: BuildingEntity){
        if(_buildingAppendList.containsKey(entity.Id)) return
        _buildingAppendList[entity.Id] = entity
    }
    fun append(entity: ConferenceEntity){
        if(_conferenceAppendList.containsKey(entity.Id)) return
        _conferenceAppendList[entity.Id] = entity
    }
    fun append(entity: DisciplineEntity){
        if(_disciplineAppendList.containsKey(entity.Id)) return
        _disciplineAppendList[entity.Id] = entity
    }
    fun append(entity: LessonEntity){
        if(_lessonAppendList.containsKey(entity.Id)) return
        _lessonAppendList[entity.Id] = entity
    }
    fun append(entity: LessonTeacherEntity){
        if(_lessonTeacherAppendList.containsKey(entity.Id)) return
        _lessonTeacherAppendList[entity.Id] = entity
    }
    fun append(entity: LessonTimeEntity){
        if(_lessonTimeAppendList.containsKey(entity.Id)) return
        _lessonTimeAppendList[entity.Id] = entity
    }
    fun append(entity: RoomEntity){
        if(_roomAppendList.containsKey(entity.Id)) return
        _roomAppendList[entity.Id] = entity
    }
    fun append(entity: StudentSubGroupEntity){
        if(_studentAppendList.containsKey(entity.Id)) return
        _studentAppendList[entity.Id] = entity
    }

    @Transaction
    fun saveData() {
        val insertDao = schedulesDao.InsertSchedulesDao()

        val buildings = _buildingAppendList.values
        insertDao.InsertBuilding(buildings.toList())

        val conference = _conferenceAppendList.values
        insertDao.InsertConference(conference.toList())

        val discipline = _disciplineAppendList.values
        insertDao.InsertDiscipline(discipline.toList())

        val lessonTeacher = _lessonTeacherAppendList.values
        insertDao.InsertLessonTeacher(lessonTeacher.toList())

        val room = _roomAppendList.values
        insertDao.InsertRoom(room.toList())

        val student = _studentAppendList.values
        insertDao.InsertStudentGroup(student.toList())

        val lessonTime = _lessonTimeAppendList.values
        insertDao.InsertLessonTime(lessonTime.toList())

        val lesson = _lessonAppendList.values
        insertDao.InsertLesson(lesson.toList())
    }
}