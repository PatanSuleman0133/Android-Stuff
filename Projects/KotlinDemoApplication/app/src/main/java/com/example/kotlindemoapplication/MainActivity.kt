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

class MainActivity : AppCompatActivity() {
    var TAG="MainActivity"
    private lateinit var my_Button: Button
    private lateinit var my_Text:TextView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        my_Button = findViewById(R.id.submit_btn)
        my_Button.setOnClickListener() {
            navigation()
        }
        my_Text=findViewById(R.id.display_text)
        val messsage=intent.getStringExtra("data")
        my_Text.setText(messsage)
    }

    private fun navigation() {
        val intent = Intent(this, SecondActivity::class.java)
        intent.putExtra("data", "This data came from screen 1")
        startActivity(intent)
    }

    override fun onStart() {
        super.onStart()
        Log.e(TAG, "onStart:", )
    }

    override fun onStop() {
        super.onStop()
        Log.e(TAG, "onStop: ", )
    }

    override fun onResume() {
        super.onResume()
        Log.v(TAG, "onResume: ", )
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.e(TAG, "onDestroy: ", )
    }

    override fun onPause() {
        super.onPause()
        Log.i(TAG, "onPause: ",)
    }

    override fun onRestart() {
        super.onRestart()
        Log.w(TAG, "onRestart: ", )
    }

}