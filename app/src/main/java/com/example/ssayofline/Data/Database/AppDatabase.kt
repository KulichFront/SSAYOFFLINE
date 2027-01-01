package com.example.ssayofline.Data.Database

import android.content.Context
import androidx.room3.Database
import androidx.room3.Room
import androidx.room3.RoomDatabase
import com.example.ssayofline.Data.Database.Dao.Schedules.SchedulesDao
import com.example.ssayofline.Data.Entity.Schedules.BuildingEntity
import com.example.ssayofline.Data.Entity.Schedules.ConferenceEntity
import com.example.ssayofline.Data.Entity.Schedules.DisciplineEntity
import com.example.ssayofline.Data.Entity.Schedules.LessonEntity
import com.example.ssayofline.Data.Entity.Schedules.LessonTeacherEntity
import com.example.ssayofline.Data.Entity.Schedules.LessonTimeEntity
import com.example.ssayofline.Data.Entity.Schedules.RoomEntity
import com.example.ssayofline.Data.Entity.Schedules.StudentSubGroupEntity

@Database(entities = [BuildingEntity::class, ConferenceEntity::class, DisciplineEntity::class,
    LessonEntity::class, LessonTeacherEntity::class, LessonTimeEntity::class,
    RoomEntity::class, StudentSubGroupEntity::class],
    version = 1,
    exportSchema = true)
abstract class AppDatabase: RoomDatabase() {
    abstract fun SchedulesDao(): SchedulesDao

    companion object{
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase{
            return INSTANCE?: synchronized(this){
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "SSAU_LK_DB"

                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}