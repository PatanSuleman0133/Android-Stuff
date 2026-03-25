package com.example.practice.fragments

import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.practice.R

class FragmentsActivity : AppCompatActivity() {

    private lateinit var fragmentonebtn: Button
    private lateinit var fragmenttwobtn: Button
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_fragments)
        fragmentonebtn = findViewById(R.id.btn_one)
        fragmenttwobtn = findViewById(R.id.btn_two)

        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, FirstFragment.newInstance())
                .commitNow()
        }

        fragmentonebtn.setOnClickListener() {
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, FirstFragment.newInstance())
                .commitNow()
        }
        fragmenttwobtn.setOnClickListener() {
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, SecondFragment.newInstance())
                .commitNow()
        }

    }
}