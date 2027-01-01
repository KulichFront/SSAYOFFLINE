package com.example.ssayofline.ui.theme.Screens



import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Devices.PIXEL_6
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun BottomNavBar(
    selectedTab: Int,
    onTabSelected: (Int) -> Unit
){

    Column(){
        HorizontalDivider(thickness = 1.dp,color=Color(0xFFE5E7EB))
        NavigationBar(
            containerColor = Color(0xFFFFFFFF),
            tonalElevation = 0.dp
        ) {
            NavigationBarItem(
                selected = selectedTab==0,
                onClick = {onTabSelected(0)},
                icon={
                    Icon(
                        imageVector = Icons.Default.DateRange,
                        contentDescription = "Расписание"
                    )
                },
                label ={
                    Text(
                        text = "Расписание",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Medium
                    )
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = Color(0xFF1565C0),
                    selectedTextColor = Color(0xFF1565C0),
                    indicatorColor = Color(0xFFDBEAFE),
                    unselectedIconColor = Color(0xFF6B7280),
                    unselectedTextColor = Color(0xFF6B7280)
                )
            )
            NavigationBarItem(
                selected = selectedTab==1,
                onClick = {onTabSelected(1)},
                icon={
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "Найти преподавателя"
                    )
                },
                label ={
                    Text(
                        text = "Найти преподавателя",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Medium
                    )
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = Color(0xFF1565C0),
                    selectedTextColor = Color(0xFF1565C0),
                    indicatorColor = Color(0xFFDBEAFE),
                    unselectedIconColor = Color(0xFF6B7280),
                    unselectedTextColor = Color(0xFF6B7280)
                )
            )
        }
    }

}


@Preview(showBackground = true, showSystemUi = true)
@Composable
fun preview1(){
    var selectedTab by remember { mutableIntStateOf(0) }
    BottomNavBar(selectedTab = selectedTab,
    onTabSelected = {selectedTab=it})
}