package com.example.ssayofline.Data.Entity.Schedules

enum class WeekDay (val id: Int){
    Monday(1){
        fun getDayName(countryCode: String = "ru"): String{
            if (countryCode == "ru") return "понедельник"
            else return ""
        }
        fun  getAbbreviationName(countryCode: String = "ru"): String {
            if (countryCode == "ru") return "пн"
            else return ""
        }
    },
    Tuesday(2){
        fun getDayName(countryCode: String = "ru"): String{
            if (countryCode == "ru") return "вторник"
            else return ""
        }
        fun  getAbbreviationName(countryCode: String = "ru"): String {
            if (countryCode == "ru") return "вт"
            else return ""
        }
    },
    Wednesday(3){
        fun getDayName(countryCode: String = "ru"): String{
            if (countryCode == "ru") return "среда"
            else return ""
        }
        fun  getAbbreviationName(countryCode: String = "ru"): String {
            if (countryCode == "ru") return "ср"
            else return ""
        }
    },
    Thursday(4){
        fun getDayName(countryCode: String = "ru"): String{
            if (countryCode == "ru") return "четверг"
            else return ""
        }
        fun  getAbbreviationName(countryCode: String = "ru"): String {
            if (countryCode == "ru") return "чт"
            else return ""
        }
    },
    Friday(5){
        fun getDayName(countryCode: String = "ru"): String{
            if (countryCode == "ru") return "пятница"
            else return ""
        }
        fun  getAbbreviationName(countryCode: String = "ru"): String {
            if (countryCode == "ru") return "пт"
            else return ""
        }
    },
    Saturday(6){
        fun getDayName(countryCode: String = "ru"): String{
            if (countryCode == "ru") return "суббота"
            else return ""
        }
        fun  getAbbreviationName(countryCode: String = "ru"): String {
            if (countryCode == "ru") return "сб"
            else return ""
        }
    },
    Sunday(7){
        fun getDayName(countryCode: String = "ru"): String{
            if (countryCode == "ru") return "воскресенье"
            else return ""
        }
        fun  getAbbreviationName(countryCode: String = "ru"): String {
            if (countryCode == "ru") return "вс"
            else return ""
        }
    };

    companion object{
        fun fromId(Id: Int?): WeekDay?{
            return entries.find { it.id == Id }
        }
    }
}
