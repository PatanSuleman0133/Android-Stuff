package com.example.practice.security

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.practice.R

class SecurityActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_security)
        val inputField = findViewById<EditText>(R.id.inputField)
        val saveButton = findViewById<Button>(R.id.saveButton)
        val retrieveButton = findViewById<Button>(R.id.retrieveButton)
        val deleteButton = findViewById<Button>(R.id.deleteButton)
        val resultText = findViewById<TextView>(R.id.resultText)

        saveButton.setOnClickListener {
            val userInput = inputField.text.toString().trim()

            if (userInput.isEmpty()) {
                Toast.makeText(this, "Please enter some text!", Toast.LENGTH_SHORT).show()
            } else {
                SecurePreferences.saveData(this, "secure_key", userInput)
                Toast.makeText(this, "Data saved securely!", Toast.LENGTH_SHORT).show()
                inputField.text.clear()
            }
        }

        retrieveButton.setOnClickListener {
            val storedData = SecurePreferences.getData(this, "secure_key")
            if (storedData.isNullOrEmpty()) {
                Toast.makeText(this, "No data found!", Toast.LENGTH_SHORT).show()
                resultText.text = "No data found"
            } else {
                resultText.text = storedData
                Toast.makeText(this, "Data retrieved successfully!", Toast.LENGTH_SHORT).show()
            }
        }

        deleteButton.setOnClickListener {
            SecurePreferences.deleteData(this, "secure_key")
            resultText.text = "Data Deleted"
            Toast.makeText(this,"Data Deleted Successfully",Toast.LENGTH_SHORT).show()

        }
    }
}