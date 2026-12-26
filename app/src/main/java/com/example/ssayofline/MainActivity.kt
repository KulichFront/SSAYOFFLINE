package com.example.ssayofline

import android.annotation.SuppressLint
import android.os.Bundle
import android.webkit.CookieManager
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import com.example.ssayofline.Data.Handlers.JsonSchedulesEntityMapper
import com.example.ssayofline.ui.theme.SSAYoflineTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

            SSAYoflineTheme {
                val initialCookies = CookieManager.getInstance().getCookie("https://lk.ssau.ru")
                var isLoggedIn by remember { mutableStateOf(!initialCookies.isNullOrEmpty()) }

                var resultText by remember { mutableStateOf("Загружаем данные...") }

                LaunchedEffect(isLoggedIn) {
                    if (isLoggedIn) {
                        try {
                            val fluoro = NetworkClient.api.getFluorography(studentId = 1598712674)
                            val timetable = NetworkClient.api.getTimetable(
                                yearId = 15,
                                week = 12,
                                groupId = 799360212
                            )

                            val fluoroText = if (fluoro.isSuccessful) {
                                fluoro.body().toString()
                            } else {
                                "Ошибка ${fluoro.code()}: ${fluoro.errorBody()?.string()}"
                            }

                            val timetableText = if (timetable.isSuccessful) {
                                JsonSchedulesEntityMapper(timetable.body())
                                timetable.body().toString()
                            } else {
                                "Ошибка ${timetable.code()}: ${timetable.errorBody()?.string()}"
                            }

                            resultText = "=== ФЛЮОРОГРАФИЯ ===\n$fluoroText\n\n" +
                                    "=== РАСПИСАНИЕ ===\n$timetableText"
                        } catch (e: Exception) {
                            resultText = "Ошибка сети: ${e.message}"
                        }
                    }
                }

                if (!isLoggedIn) {
                    SsauLoginWebView(onLoginSuccess = { isLoggedIn = true })
                } else {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .systemBarsPadding()
                            .padding(16.dp)
                            .verticalScroll(rememberScrollState())
                    ) {
                        Text(text = resultText)
                    }
                }
            }
        }
    }
}

@SuppressLint("SetJavaScriptEnabled")
@Composable
fun SsauLoginWebView(onLoginSuccess: () -> Unit) {
    var currentUrl by remember { mutableStateOf("Загрузка страницы входа...") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .systemBarsPadding()
    ) {
        AndroidView(
            modifier = Modifier.fillMaxSize(),
            factory = { context ->
                WebView(context).apply {
                    // 1. Обязательно задаем размеры, иначе в Compose бывает белый экран
                    layoutParams = android.view.ViewGroup.LayoutParams(
                        android.view.ViewGroup.LayoutParams.MATCH_PARENT,
                        android.view.ViewGroup.LayoutParams.MATCH_PARENT
                    )
                    settings.javaScriptEnabled = true
                    settings.domStorageEnabled = true

                    val cookieManager = CookieManager.getInstance()
                    cookieManager.setAcceptCookie(true)
                    cookieManager.setAcceptThirdPartyCookies(this, true)

                    webViewClient = object : WebViewClient() {
                        // 2. Пропускаем сертификаты Минцифры на сайте вуза
                        @SuppressLint("WebViewClientOnReceivedSslError")
                        override fun onReceivedSslError(
                            view: WebView?,
                            handler: android.webkit.SslErrorHandler?,
                            error: android.net.http.SslError?
                        ) {
                            handler?.proceed()
                        }

                        override fun onPageFinished(view: WebView?, url: String?) {
                            super.onPageFinished(view, url)
                            if (url != null) {
                                currentUrl = url
                                // Если зашли в ЛК и это уже не страница логина
                                if (url.startsWith("https://lk.ssau.ru") && !url.substringBefore("?").contains("/login")) {
                                    cookieManager.flush()
                                    onLoginSuccess()
                                }
                            }
                        }
                        override fun doUpdateVisitedHistory(view: WebView?, url: String?, isReload: Boolean) {
                            super.doUpdateVisitedHistory(view, url, isReload)
                            if (url != null && url.contains("lk.ssau.ru") && !url.substringBefore("?").contains("/login")) {
                                cookieManager.flush()
                                onLoginSuccess()
                            }
                        }
                    }
                    loadUrl("https://lk.ssau.ru")
                }
            }
        )
    }
}
