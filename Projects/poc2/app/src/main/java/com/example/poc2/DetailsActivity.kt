package com.example.poc2

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity


class DetailsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_details)

        val imageView: ImageView = findViewById(R.id.detail_image)
        val textView: TextView = findViewById(R.id.detail_name)
        val desView: TextView = findViewById(R.id.detail_description)

        // Retrieve data from intent
        val imageResId = intent.getIntExtra("image", 0)
        val name = intent.getStringExtra("name")
        val description = intent.getStringExtra("discription")

        // Set the data to views
        imageView.setImageResource(imageResId)
        textView.text = name
        desView.text = description
    }
}