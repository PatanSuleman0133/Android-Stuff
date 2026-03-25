package com.example.practice.toolbar

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import com.example.practice.R

class ToolbarActivity2 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_toolbar2)

        val tool: Toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(tool)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDisplayShowHomeEnabled(true)
        tool.setNavigationOnClickListener {
            finish()
        }

    }
}
