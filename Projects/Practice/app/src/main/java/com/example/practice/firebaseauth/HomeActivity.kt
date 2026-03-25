package com.example.practice.firebaseauth

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.practice.R
import com.google.firebase.auth.FirebaseAuth

class HomeActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_home)
        auth=FirebaseAuth.getInstance()
        val logoutButton:Button = findViewById(R.id.logoutButton)
        logoutButton.setOnClickListener {
            auth.signOut()
            LoginNavigation()
            finish()
        }
        val crashButton = findViewById<Button>(R.id.crashButton)
        crashButton.setOnClickListener {
            throw RuntimeException("Test Crash!") // ✅ This will trigger Firebase Crashlytics
        }

    }
    private fun LoginNavigation(){
        val intent=Intent(this,LoginActivity::class.java)
        startActivity(intent)
    }
}