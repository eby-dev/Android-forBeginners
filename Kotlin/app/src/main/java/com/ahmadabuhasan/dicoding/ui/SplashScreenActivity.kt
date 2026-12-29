package com.ahmadabuhasan.dicoding.ui

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.Window
import android.view.WindowManager
import androidx.appcompat.app.AppCompatActivity
import com.ahmadabuhasan.dicoding.databinding.ActivitySplashScreenBinding

@SuppressLint("CustomSplashScreen")
class SplashScreenActivity : AppCompatActivity() {

    private val mainHandler = Handler(Looper.getMainLooper())
    private val openMainActivity = Runnable {
        startActivity(Intent(this, MainActivity::class.java))
        finish()
    }

    @Suppress("DEPRECATION")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        supportRequestWindowFeature(Window.FEATURE_NO_TITLE)
        window.addFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN)

        val binding = ActivitySplashScreenBinding.inflate(layoutInflater)
        setContentView(binding.root)

        mainHandler.postDelayed(openMainActivity, SPLASH_DURATION_MS)
    }

    override fun onDestroy() {
        mainHandler.removeCallbacks(openMainActivity)
        super.onDestroy()
    }

    companion object {
        private const val SPLASH_DURATION_MS = 2_000L
    }
}
