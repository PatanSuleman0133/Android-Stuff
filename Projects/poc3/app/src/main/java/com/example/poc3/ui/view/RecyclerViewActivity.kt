package com.example.poc3.ui.view

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.poc3.R
import com.example.poc3.ui.viewmodel.UserViewModel
import kotlinx.coroutines.launch

class RecyclerViewActivity : AppCompatActivity() {
    private  val userViewModel: UserViewModel by viewModels()
    private lateinit var adaptor: Adaptor
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_recycler_view)
        val recyclerView = findViewById<RecyclerView>(R.id.rclview)
        adaptor = Adaptor()
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adaptor
        lifecycleScope.launch {
            userViewModel.allUser.collect { users ->
                adaptor.submitList(users)
            }
        }
    }
}