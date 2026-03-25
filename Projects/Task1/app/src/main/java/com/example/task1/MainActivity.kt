package com.example.task1

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    private lateinit var myButton: Button
    private lateinit var myText: TextView


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val message = intent.getStringExtra("data")
        myText = findViewById(R.id.msg_text)
        myText.setText(message)

        myButton = findViewById(R.id.start_btn)
        myButton.setOnClickListener() {
            actionNavigation()
        }
    }

    private fun actionNavigation() {
        val intent = Intent(this, SecondActivity::class.java)
        intent.putExtra("data", "GOOD MORNING,\nThis Message is from Screen One")
        startActivity(intent)
    }
}