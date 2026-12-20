
package com.example.ssayofline

import com.google.gson.JsonElement
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface SsauApiService {

    // @GET — путь к методу на сервере (без основного домена)
    @GET("api/proxy/timetable/get-timetable")
    suspend fun getTimetable(
        // @Query — всё, что в ссылке идет после знака вопроса (?)
        @Query("yearId") yearId: Int,
        @Query("week") week: Int,
        @Query("userType") userType: String = "student",
        @Query("groupId") groupId: Long
    ): Response<JsonElement>

    // ДОПИШИ САМ ПО АНАЛОГИИ:
    // Сделай такую же suspend fun getFluorography для пути "api/proxy/widget/fluorography"
    // с одним параметром @Query("id") studentId: Long
    @GET("api/proxy/widget/fluorography")
    suspend fun getFluorography(
        @Query("id") studentId:Long
    ): Response<JsonElement>
}
