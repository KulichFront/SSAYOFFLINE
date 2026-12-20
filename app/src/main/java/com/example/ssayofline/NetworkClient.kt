package com.example.ssayofline

import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object NetworkClient {
    private val okHttpClient = OkHttpClient.Builder()
        .addInterceptor(SsauCookieInterceptor())
        .build()
    val api= Retrofit.Builder()
        .baseUrl("https://lk.ssau.ru/")
        .client(okHttpClient)
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(SsauApiService::class.java)
}