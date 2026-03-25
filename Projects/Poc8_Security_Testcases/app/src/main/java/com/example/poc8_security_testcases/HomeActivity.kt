package com.example.poc8_security_testcases

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class HomeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_home)

        val (email, password) = SecurePreferences.getCredentials(this)

        val emailTextView: TextView? = findViewById(R.id.tv_email)
        val passwordTextView: TextView? = findViewById(R.id.tv_password)
        val logoutButton: Button? = findViewById(R.id.btn_logout)

        emailTextView?.text = email ?: getString(R.string.no_email)
        passwordTextView?.text = password ?: getString(R.string.no_password)

        logoutButton?.setOnClickListener {
            SecurePreferences.clearAllData(this)
            navigateToLogin()
        }
    }

    private fun navigateToLogin() {
        val intent = Intent(this, MainActivity::class.java)
        startActivity(intent)
        finish()
    }
}
