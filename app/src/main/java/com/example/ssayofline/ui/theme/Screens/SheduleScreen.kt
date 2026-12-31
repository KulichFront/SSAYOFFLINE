package com.example.ssayofline.ui.theme.Screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowLeft
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.currentComposer
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment

import androidx.compose.ui.draw.clip

import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Devices.PIXEL_6
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.example.ssayofline.Data.Entity.Schedules.LessonEntity
import com.example.ssayofline.Data.Entity.Schedules.WeekDay

@Composable
fun SheduleScreen(){
    var selectedTab by remember {mutableIntStateOf(0)}
    var weekCurrent by remember{mutableIntStateOf(12)}
    var selectedDay by remember {mutableStateOf(WeekDay.Monday)}
    Column(
        Modifier
        .fillMaxSize()
        .background(Color(0xFFF4F6F9))
        .systemBarsPadding())
    {
        Column(Modifier.weight(1f)){
            TopBar(isOffline = false, onRefresh = {})
            WeekSelector(weekCurrent,
                onWeekCurrent = {weekCurrent=it})
            DaySelector(selectedDay,
                onSelectedDay = {selectedDay=it})
        }
        BottomNavBar(selectedTab=selectedTab,
            onTabSelected = {selectedTab=it})
    }
}

@Composable
fun TopBar(
    isOffline: Boolean = false,
    onRefresh: () -> Unit = {}
) {
    val statusBgColor = if (isOffline) Color(0xFFFFF3E0) else Color(0xFFE8F5E9)
    val statusTextColor = if (isOffline) Color(0xFFE65100) else Color(0xFF1B5E20)
    val statusText = if (isOffline) "Офлайн-режим (из кэша)" else "Синхронизировано с ЛК"

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(Modifier.weight(1f)) {
            Text(
                text = "Моё расписание",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF111827)
            )
            Spacer(Modifier.height(6.dp))
            Surface(
                shape = RoundedCornerShape(50),
                color = statusBgColor
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                ) {
                    Box(
                        Modifier
                            .size(6.dp)
                            .clip(CircleShape)
                            .background(statusTextColor)
                    )
                    Spacer(Modifier.width(6.dp))
                    Text(
                        text = statusText,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium,
                        color = statusTextColor
                    )
                }
            }
        }

        Surface(
            modifier = Modifier
                .size(40.dp)
                .clip(RoundedCornerShape(12.dp))
                .clickable { onRefresh() },
            shape = RoundedCornerShape(12.dp),
            color = Color(0xFFFFFFFF),
            border = BorderStroke(1.dp, Color(0xFFE5E7EB))
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = Icons.Default.Refresh,
                    contentDescription = "Обновить",
                    modifier = Modifier.size(20.dp),
                    tint = Color(0xFF374151)
                )
            }
        }
    }
}

@Composable
fun WeekSelector(
    weekCurrent:Int,
    onWeekCurrent:(Int)->Unit
){

    Row(
        modifier=Modifier.fillMaxWidth()
            .padding(horizontal = 16.dp,vertical=8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ){
        IconButton(
            onClick = {if(weekCurrent>1) {onWeekCurrent(weekCurrent-1)} }
        ) {
            Icon(
                imageVector = Icons.Default.KeyboardArrowLeft,
                contentDescription = "назад"
            )
        }
        Text(
            text="Неделя: "+weekCurrent,
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold,
            color=Color(0xFF111827)
        )
        IconButton(
            onClick = {onWeekCurrent(weekCurrent+1)}
        ) {
            Icon(
                imageVector = Icons.Default.KeyboardArrowRight,
                contentDescription = "вперед"
            )
        }
    }

}


@Composable
fun DaySelector(selectedDay: WeekDay,
                onSelectedDay:(WeekDay)->Unit){

    val days = WeekDay.entries.filter { it!= WeekDay.Sunday }
    Row(modifier=Modifier.fillMaxWidth()
        .padding(horizontal = 16.dp, vertical = 6.dp)
    , horizontalArrangement =Arrangement.spacedBy(8.dp))
    {
        days.forEach { day ->
            Box(modifier=Modifier.weight(1f)
                .height(36.dp)
                .clip(RoundedCornerShape(50.dp))
                .background(if(day==selectedDay) Color(0xFF1565C0) else Color(0xFFE8ECF2))
                .clickable{onSelectedDay(day)}
            ,contentAlignment = Alignment.Center)
            {
                Text(
                    text=day.getAbbreviationName().replaceFirstChar { it.uppercase() },
                   color=if(selectedDay==day) Color(0xFFFFFFFF) else Color(0xFF4B5563)
                )
            }
        }
    }
}




@Composable
fun LessonCard(
    lesson: LessonEntity,
    isCurrent: Boolean=false
)
{
    
}

@Preview(showBackground = true, showSystemUi = true, device = PIXEL_6)
@Composable
fun preview(){
    SheduleScreen()
}