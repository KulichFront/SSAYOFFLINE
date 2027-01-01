package com.example.ssayofline.Data.Entity.Schedules

enum class WeekDay (val id: Int){


    Monday(1){
        override fun getDayName(countryCode: String): String{
            if (countryCode == "ru") return "понедельник"
            else return ""
        }
        override fun  getAbbreviationName(countryCode: String): String {
            if (countryCode == "ru") return "пн"
            else return ""
        }
    },
    Tuesday(2){
        override fun getDayName(countryCode: String  ): String{
            if (countryCode == "ru") return "вторник"
            else return ""
        }
        override fun  getAbbreviationName(countryCode: String ): String {
            if (countryCode == "ru") return "вт"
            else return ""
        }
    },
    Wednesday(3){
        override fun getDayName(countryCode: String ): String{
            if (countryCode == "ru") return "среда"
            else return ""
        }
        override fun  getAbbreviationName(countryCode: String ): String {
            if (countryCode == "ru") return "ср"
            else return ""
        }
    },
    Thursday(4){
        override fun getDayName(countryCode: String ): String{
            if (countryCode == "ru") return "четверг"
            else return ""
        }
        override fun  getAbbreviationName(countryCode: String ): String {
            if (countryCode == "ru") return "чт"
            else return ""
        }
    },
    Friday(5){
        override fun getDayName(countryCode: String ): String{
            if (countryCode == "ru") return "пятница"
            else return ""
        }
        override fun  getAbbreviationName(countryCode: String ): String {
            if (countryCode == "ru") return "пт"
            else return ""
        }
    },
    Saturday(6){
        override fun getDayName(countryCode: String): String{
            if (countryCode == "ru") return "суббота"
            else return ""
        }
        override fun  getAbbreviationName(countryCode: String ): String {
            if (countryCode == "ru") return "сб"
            else return ""
        }
    },
    Sunday(7){
        override fun getDayName(countryCode: String ): String{
            if (countryCode == "ru") return "воскресенье"
            else return ""
        }
        override fun  getAbbreviationName(countryCode: String ): String {
            if (countryCode == "ru") return "вс"
            else return ""
        }
    };
    abstract fun getDayName(countryCode: String = "ru"): String
    abstract fun getAbbreviationName(countryCode: String = "ru"): String

    companion object{
        fun fromId(Id: Int?): WeekDay?{
            return entries.find { it.id == Id }
        }
    }
}
