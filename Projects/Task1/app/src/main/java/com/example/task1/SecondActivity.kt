package com.example.task1

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class SecondActivity : AppCompatActivity() {
    private lateinit var myBack: Button
    private lateinit var myNext: Button
    private lateinit var myText: TextView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_second)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val message = intent.getStringExtra("data")
        myText = findViewById(R.id.msg_text)
        myBack = findViewById(R.id.back_btn)
        myNext = findViewById(R.id.nxt_btn)

        myText.setText(message)

        myNext.setOnClickListener() {
            nextNavigation()
        }
        myBack.setOnClickListener() {
            backNavigation()
        }

    }

    private fun nextNavigation() {
        val intent = Intent(this, ThirdActivity::class.java)
        intent.putExtra("data", "GOOD AFTERNOON,\nThis Message is from Screen two")
        startActivity(intent)
    }

    private fun backNavigation() {
        val intent = Intent(this, MainActivity::class.java)
        intent.putExtra("data", "GOOD AFTERNOON,\nThis Message is from Screen two")
        startActivity(intent)
    }
}