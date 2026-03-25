package com.example.practice.retrofit

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.practice.R

class ApiActivity : AppCompatActivity() {
    private lateinit var btnFetch:Button
    private lateinit var tvResult:TextView
    private val viewModel:UserViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_api)
        btnFetch=findViewById(R.id.btnFetch)
        tvResult=findViewById(R.id.tvResult)

        btnFetch.setOnClickListener(){
                viewModel.fetchUsers()
        }
        viewModel.users.observe(this){users ->
            tvResult.text = users.joinToString("\n\n") { "ID: ${it.id}, Name: ${it.name}, Email: ${it.email}" }
        }
        viewModel.error.observe(this) { errorMessage ->
            tvResult.text = errorMessage
        }
    }
}