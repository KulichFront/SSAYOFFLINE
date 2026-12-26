package com.example.ssayofline

import android.webkit.CookieManager
import okhttp3.Interceptor
import okhttp3.Response

class SsauCookieInterceptor: Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val originalRequest = chain.request()
        val url = originalRequest.url.toString()

        val cookies = CookieManager.getInstance().getCookie(url)

        val requestBuilder=originalRequest.newBuilder()
            .addHeader("Accept","application/json")
            .addHeader("X-Requested-With", "XMLHttpRequest")
            .addHeader("Referer","https://lk.ssau.ru")
        if(!cookies.isNullOrEmpty()){

            requestBuilder.addHeader("Cookie",cookies)
        }
        return chain.proceed(requestBuilder.build())
    }
}