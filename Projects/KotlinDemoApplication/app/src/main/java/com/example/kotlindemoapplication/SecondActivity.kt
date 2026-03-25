package com.example.kotlindemoapplication

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class SecondActivity : AppCompatActivity() {
    private lateinit var text_View:TextView
    private lateinit var my_Button:Button
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_second)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        text_View=findViewById(R.id.display_text)
        val message=intent.getStringExtra("data")
        text_View.setText(message)
        my_Button=findViewById(R.id.submit_btn)
        my_Button.setOnClickListener(){
            navigation()
        }
    }
    private fun navigation(){
        var intent=Intent(this ,ThirdActivity::class.java)
        intent.putExtra("data","This Message is for  screen 2")
        startActivity(intent)
    }

    override fun onStart() {
        super.onStart()
        Log.e("message","on Start method")
    }

    override fun onStop() {
        super.onStop()
        Log.e("message","On Stop method")

    }
}