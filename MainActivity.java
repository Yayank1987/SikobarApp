package com.sikobarlabs.matriks;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.KeyEvent;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.appcompat.app.AppCompatActivity;

/**
 * Sikobar Matriks — AI Smart Assistant
 *
 * Aplikasi ini adalah pembungkus (WebView shell) dari kalkulator brewing kopi
 * "Sikobar Matriks" yang seluruh logikanya (HTML + CSS + JavaScript) berjalan
 * 100% di sisi client, tanpa server / API eksternal. File sumbernya disimpan
 * di assets/index.html dan dimuat langsung dari penyimpanan lokal aplikasi.
 */
public class MainActivity extends AppCompatActivity {

    private WebView webView;

    @SuppressLint("SetJavaScriptEnabled")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        webView = findViewById(R.id.webview);

        WebSettings settings = webView.getSettings();
        // index.html memakai JavaScript murni utk semua kalkulasi (dripper, grinder, suhu, timeline) — wajib aktif.
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setLoadWithOverviewMode(true);
        settings.setUseWideViewPort(true);
        settings.setAllowFileAccess(true);
        settings.setAllowContentAccess(true);
        settings.setCacheMode(WebSettings.LOAD_DEFAULT);

        // Halaman memuat Google Fonts via <link> — biarkan WebView load resource itu via jaringan,
        // dan jika tidak ada koneksi, browser engine akan otomatis fallback ke font sistem.
        webView.setWebViewClient(new WebViewClient());
        webView.setWebChromeClient(new WebChromeClient());

        webView.loadUrl("file:///android_asset/index.html");
    }

    /** Tombol back Android menavigasi riwayat WebView dulu, baru keluar aplikasi jika sudah di awal. */
    @Override
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if (keyCode == KeyEvent.KEYCODE_BACK && webView.canGoBack()) {
            webView.goBack();
            return true;
        }
        return super.onKeyDown(keyCode, event);
    }
}
