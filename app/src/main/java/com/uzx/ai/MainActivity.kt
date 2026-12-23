package com.uzx.ai
import android.os.Bundle
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.appcompat.app.AppCompatActivity
class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val wv = WebView(this)
        wv.webViewClient = WebViewClient()
        wv.settings.javaScriptEnabled = true
        wv.settings.domStorageEnabled = true
        setContentView(wv)
        wv.loadUrl("file:///android_asset/uzx_ui.html")
    }
}
