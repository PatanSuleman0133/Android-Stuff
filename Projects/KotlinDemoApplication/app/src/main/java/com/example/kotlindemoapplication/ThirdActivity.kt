package com.example.kotlindemoapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ThirdActivity : AppCompatActivity() {
    private lateinit var my_Text:TextView
    private lateinit var my_Button:Button
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_third)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        my_Text=findViewById(R.id.display_text)
        var message=intent.getStringExtra("data")
        my_Text.setText(message)
        my_Button=findViewById(R.id.submit_btn)
        my_Button.setOnClickListener(){
            navigation()
        }
    }
        private fun navigation(){
            var intent=Intent(this,MainActivity::class.java)
            intent.putExtra("data","This message is from screen 3")
            startActivity(intent)
        }
}