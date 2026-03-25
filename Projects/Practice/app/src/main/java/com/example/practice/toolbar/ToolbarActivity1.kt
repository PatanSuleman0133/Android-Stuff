package com.example.practice.toolbar

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.widget.Toolbar
import androidx.appcompat.app.AppCompatActivity
import com.example.practice.R
import com.google.android.material.floatingactionbutton.FloatingActionButton

class ToolbarActivity1 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_toolbar1)

        val toolBar: Toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolBar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDisplayShowHomeEnabled(true)
        toolBar.setNavigationOnClickListener {
            finish()
        }

        val btn: FloatingActionButton = findViewById(R.id.btnGoToSecondScreen)
        btn.setOnClickListener {
            nextNavigation()
        }
    }
    private fun nextNavigation(){
        val intent = Intent(this, ToolbarActivity2::class.java)
        startActivity(intent)
    }
}
