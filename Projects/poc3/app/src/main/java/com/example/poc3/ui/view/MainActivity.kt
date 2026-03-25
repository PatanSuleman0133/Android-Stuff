package com.example.poc3.ui.view

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.poc3.R
import com.example.poc3.data.User
import com.example.poc3.ui.viewmodel.UserViewModel

class MainActivity : AppCompatActivity() {
    private val userViewModel: UserViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val nameEditText: EditText = findViewById(R.id.et_name)
        val emailEditText: EditText = findViewById(R.id.et_email)
        val addButton: Button = findViewById(R.id.btn_add)
        val viewButton: TextView = findViewById(R.id.btn_view)

        addButton?.setOnClickListener() {
            val name = nameEditText.text.toString()
            val email = emailEditText.text.toString()
            AddUser(name, email)
        }
        viewButton.setOnClickListener() {
            Navigation()
        }
    }

    private fun Navigation() {
        val intent = Intent(this, RecyclerViewActivity::class.java)
        startActivity(intent)
    }

    private fun AddUser(name: String, email: String) {
        if (name.isEmpty() || email.isEmpty()) {
            Toast.makeText(this, "Please enter all fields", Toast.LENGTH_SHORT).show()
            return
        }
        if (!isValidEmail(email)) {
            Toast.makeText(this, "Invalid Email Address", Toast.LENGTH_SHORT).show()
            return
        }
        val user = User(id = 0, name = name, email = email)
        userViewModel.insertUser(user)
        Toast.makeText(this, "User Added", Toast.LENGTH_SHORT).show()

    }

    private fun isValidEmail(email: String): Boolean {
        return Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }
}