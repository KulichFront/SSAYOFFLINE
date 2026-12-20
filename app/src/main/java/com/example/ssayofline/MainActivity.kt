package com.example.ssayofline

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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import com.example.ssayofline.ui.theme.SSAYoflineTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SSAYoflineTheme {

                    var isLoggedIn by remember { mutableStateOf(false) }
                    var resultText by remember { mutableStateOf("Загружаем данные...") }
                LaunchedEffect(isLoggedIn){
                    if (isLoggedIn) {
                        try {
                            val fluoro = NetworkClient.api.getFluorography(studentId = 1598712674)
                            val timetable = NetworkClient.api.getTimetable(
                                yearId = 15,
                                week = 12,
                                groupId = 799360212
                            )

                            resultText = "=== ФЛЮОРОГРАФИЯ ===\n${fluoro.body()}\n\n" +
                                    "=== РАСПИСАНИЕ ===\n${timetable.body()}"
                        } catch (e: Exception) {
                            resultText = "Ошибка: ${e.message}"
                        }
                    }
                }

                if (!isLoggedIn) {
                    SsauLoginWebView(onLoginSuccess = { isLoggedIn = true })
                } else {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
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

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    SSAYoflineTheme {
        Greeting("Android")
    }
}


@Composable
fun SsauLoginWebView(onLoginSuccess: () -> Unit){
    AndroidView(
        modifier=Modifier.fillMaxSize(),
        factory = {context->
            WebView(context).apply{
                settings.javaScriptEnabled=true
                settings.domStorageEnabled=true
                val cookieManager= CookieManager.getInstance()
                cookieManager.setAcceptCookie(true)
                cookieManager.setAcceptThirdPartyCookies(this, true)
                webViewClient=object : WebViewClient(){
                    override fun onPageFinished(view: WebView?, url: String?) {
                        if(url!=null && !url.contains("/account/login")){
                            cookieManager.flush()
                            onLoginSuccess()
                        }
                    }
                }
                loadUrl("https://ssau.ru")
            }
        }
    )
}

