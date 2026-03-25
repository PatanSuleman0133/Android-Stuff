package com.example.practice.animations

import android.os.Bundle
import android.view.View
import android.view.animation.Animation
import android.view.animation.AnimationUtils
import android.widget.Button
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.practice.R

class AnimationActivity : AppCompatActivity() {
    private var imageView: ImageView? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_animation)

        imageView = findViewById(R.id.imageView)
        val fadein: Button? = findViewById(R.id.fade_in)
        val fadeout: Button? = findViewById(R.id.fade_out)
        val zoomin: Button? = findViewById(R.id.zoom_in)
        val zoomout: Button? = findViewById(R.id.zoom_out)
        val slideup: Button? = findViewById(R.id.slide_up)
        val slidedown: Button? = findViewById(R.id.slide_down)
        val rotate: Button? = findViewById(R.id.rotate)
        val bounce: Button? = findViewById(R.id.bounce)

        fadein?.setOnClickListener() {
            Animations(R.anim.fade_in)
        }
        fadeout?.setOnClickListener(){
            Animations(R.anim.fade_out)
        }
        zoomin?.setOnClickListener(){
            Animations(R.anim.zoom_in)
        }
        zoomout?.setOnClickListener(){
            Animations(R.anim.zoom_out)
        }
        slideup?.setOnClickListener(){
            Animations(R.anim.slide_up)
        }
        slidedown?.setOnClickListener(){
            Animations(R.anim.slide_down)
        }
        rotate?.setOnClickListener(){
            Animations(R.anim.rotate)
        }
        bounce?.setOnClickListener(){
            Animations(R.anim.bounce)
        }
    }
    private fun Animations(path: Int) {
        imageView?.visibility = View.VISIBLE
        val animationAction: Animation = AnimationUtils.loadAnimation(this, path)
        imageView?.startAnimation(animationAction)
    }
}