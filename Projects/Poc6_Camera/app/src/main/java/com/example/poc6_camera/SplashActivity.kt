package com.example.poc6_camera

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.animation.Animation
import android.view.animation.AnimationUtils
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity


class SplashActivity : AppCompatActivity() {
    private lateinit var logo: ImageView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_splash)

        logo = findViewById(R.id.splash_logo)
        startLogoAnimation()
        navigateToMainScreen()

    }
    private fun startLogoAnimation() {
        val fadeIn: Animation? = AnimationUtils.loadAnimation(this, R.anim.fade_in)
        val scaleUp: Animation? = AnimationUtils.loadAnimation(this, R.anim.scale_up)

        logo?.apply {
            startAnimation(fadeIn)
            startAnimation(scaleUp)
        }
    }

    private fun navigateToMainScreen() {
        Handler(Looper.getMainLooper()).postDelayed({
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }, 2500)
    }
}