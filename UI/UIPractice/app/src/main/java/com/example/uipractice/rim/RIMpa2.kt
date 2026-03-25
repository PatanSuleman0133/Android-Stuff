package com.example.uipractice.rim

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatButton
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.uipractice.R

class RIMpa2 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_rimpa2)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val cardView= findViewById<AppCompatButton>(R.id.to)
        cardView.setOnClickListener {
            cardView.isSelected = !cardView.isSelected
        }

        val cardView2= findViewById<AppCompatButton>(R.id.from)
        cardView2.setOnClickListener {
            cardView2.isSelected = !cardView2.isSelected
        }

        val cardView3= findViewById<AppCompatButton>(R.id.selectFlight)
        cardView3.setOnClickListener {
            cardView3.isSelected = !cardView3.isSelected
        }

    }
}