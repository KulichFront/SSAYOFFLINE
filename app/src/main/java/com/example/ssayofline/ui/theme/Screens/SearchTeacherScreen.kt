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
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.KeyboardArrowLeft
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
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
import androidx.compose.ui.text.style.TextOverflow
import com.example.ssayofline.Data.Entity.Schedules.LessonEntity
import com.example.ssayofline.Data.Entity.Schedules.LessonType
import com.example.ssayofline.Data.Entity.Schedules.WeekDay
import com.example.ssayofline.Data.Objects.LessonObject

@Composable
fun SearchTeacherScreen(){
    var searchQuery by remember { mutableStateOf("") }
    var currentWeek by remember { mutableIntStateOf(12) }
    var selectedDay by remember { mutableStateOf(WeekDay.Thursday) }
    var selectedTab by remember {mutableIntStateOf(1)}
    Column(modifier = Modifier
        .fillMaxSize()
        .background(Color(0xFFF4F6F9))
        .systemBarsPadding()
        )
    {
        Column(Modifier.weight(1f))
        {
            TopBarSearch(
                searchQuery,
                {searchQuery=it}
            )
            WeekSelector(
                currentWeek,
                {currentWeek=it}
            )
            DaySelector(
                selectedDay,
                {selectedDay=it}
                )
        }
        BottomNavBar(
            selectedTab=selectedTab,
            onTabSelected = {selectedTab=it}
        )
    }
}
@Composable
fun TopBarSearch(
    seacrhQuery: String,
    onSearchQuery:(String)->Unit
){
    Column {
        Row(
            Modifier.fillMaxWidth()
                .padding(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 12.dp)
        )
        {
            Text(
                text = "Поиск преподавателя",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF111827)
            )
        }

            OutlinedTextField(value = seacrhQuery
                , onValueChange = { onSearchQuery (it)}
                ,Modifier.fillMaxWidth()
                    .padding(horizontal = 16.dp),
                shape = RoundedCornerShape(14.dp),
                singleLine = true,
                placeholder = {
                    Text(text = "Введите фамилию...", color = Color(0xFF6B7280))
                },
                leadingIcon = {Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = "Найти"
                )},
                trailingIcon = {if(!seacrhQuery.isNullOrEmpty()){
                    IconButton(onClick = {onSearchQuery("")}){
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription ="Очистить"
                        )
                    }
                } },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = Color(0xFFFFFFFF),
                    unfocusedContainerColor = Color(0xFFFFFFFF),
                    focusedBorderColor = Color(0xFF1565C0),
                    unfocusedBorderColor = Color(0xFFE5E7EB)
                )
            )



        
    }
}


@Composable
fun LessonCard(
    lesson: LessonObject,
    isCurrent: Boolean = false
) {
    val (typeText, badgeBgColor, badgeTextColor) = when (lesson.Type) {
        LessonType.Lecture -> Triple("ЛЕКЦИЯ", Color(0xFFE0F2FE), Color(0xFF0369A1))
        LessonType.Practice -> Triple("ПРАКТИКА", Color(0xFFDCFCE7), Color(0xFF15803D))
        LessonType.LABORATORY -> Triple("ЛАБОРАТОРНАЯ", Color(0xFFF3E8FF), Color(0xFF7E22CE))
         else-> Triple("ЗАНЯТИЕ", Color(0xFFF1F5F9), Color(0xFF475569))

    }

    val roomText = if (lesson.IsOnline == 1 || lesson.Room.Name.isBlank()) {
        "Онлайн"
    } else {
        "${lesson.Room.Name}-${lesson.Building.Name}"
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFFFFFFF)),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        border = if (isCurrent) BorderStroke(1.5.dp, Color(0xFF1565C0)) else null
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier.width(48.dp),
                horizontalAlignment = Alignment.Start
            ) {
                Text(
                    text = lesson.Time.beginTime,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF111827)
                )
                Spacer(Modifier.height(2.dp))
                Text(
                    text = lesson.Time.endTime,
                    fontSize = 13.sp,
                    color = Color(0xFF6B7280)
                )
            }

            Spacer(Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = badgeBgColor
                ) {
                    Text(
                        text = typeText,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = badgeTextColor
                    )
                }

                Spacer(Modifier.height(6.dp))

                Text(
                    text = lesson.Discipline.Name,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF111827),
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )

                if (lesson.Teacher.Name.isNotBlank()) {
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = lesson.Teacher.Name,
                        fontSize = 13.sp,
                        color = Color(0xFF6B7280),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                if (isCurrent) {
                    Spacer(Modifier.height(6.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            Modifier
                                .size(6.dp)
                                .clip(CircleShape)
                                .background(Color(0xFF1565C0))
                        )
                        Spacer(Modifier.width(6.dp))
                        Text(
                            text = "Сейчас идёт",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium,
                            color = Color(0xFF1565C0)
                        )
                    }
                }
            }

            Spacer(Modifier.width(12.dp))

            Surface(
                shape = RoundedCornerShape(12.dp),
                color = if (isCurrent) Color(0xFFDBEAFE) else Color(0xFFF1F5F9)
            ) {
                Text(
                    text = roomText,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                    fontSize = 14.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = if (isCurrent) Color(0xFF1E40AF) else Color(0xFF1E293B)
                )
            }
        }
    }
}



@Preview(showBackground = true, showSystemUi = true, device = PIXEL_6)
@Composable
fun screens(){
    SearchTeacherScreen()
}