package com.example.ssayofline.data

import android.content.Context

class UserPrefs(context: Context){
    private val prefs=context.getSharedPreferences("ssau_prefs",Context.MODE_PRIVATE)

    var groupId: Long
        get()=prefs.getLong("group_id",-1L)
        set(value)=prefs.edit().putLong("group_id",value).apply()


    var studentId: Long
        get()=prefs.getLong("student_id",-1L)
        set(value)=prefs.edit().putLong("student_id",value).apply()


    var yearId: Int
        get()=prefs.getInt("year_id",15)
        set(value)=prefs.edit().putInt("year_id",value).apply()


    var weekId: Int
        get()=prefs.getInt("week_id",12)
        set(value)=prefs.edit().putInt("week_id",value).apply()

}