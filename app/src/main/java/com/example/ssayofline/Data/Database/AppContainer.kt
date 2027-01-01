package com.example.ssayofline.Data.Database

import android.content.Context
import com.example.ssayofline.Data.Database.Dao.Schedules.GetSchedulesDao
import com.example.ssayofline.Data.Database.Dao.Schedules.InsertSchedulesDao
import com.example.ssayofline.Data.Database.Dao.Schedules.UpdateSchedulesDao

class AppContainer(context: Context) {

    private val database = AppDatabase.getInstance(context)


    val deleteSchedulesDao = database.DeleteSchedulesDao()
    val getSchedulesDao = database.GetSchedulesDao()
    val insertSchedulesDao = database.InsertSchedulesDao()
    val updateSchedulesDao = database.UpdateSchedulesDao()
}