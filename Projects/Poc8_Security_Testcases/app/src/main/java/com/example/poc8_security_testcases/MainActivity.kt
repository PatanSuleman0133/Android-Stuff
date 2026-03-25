package com.example.poc8_security_testcases

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private lateinit var emailId: EditText
    private lateinit var passwordId: EditText
    private lateinit var loginButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        //checking here
        if (isUserLoggedIn()) {
            navigateToHome()
            return
        }

        setContentView(R.layout.activity_main)

        emailId = findViewById(R.id.dt_email)
        passwordId = findViewById(R.id.dt_password)
        loginButton = findViewById(R.id.loginButton)

        loginButton.setOnClickListener {
            val email = emailId.text.toString().trim()
            val password = passwordId.text.toString().trim()
            loginUser(email, password)
        }
    }

    private fun loginUser(email: String, password: String) {
        if (email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, getString(R.string.enter_both_email_password), Toast.LENGTH_SHORT)
                .show()
            return
        }
        if (password.length < 6) {
            Toast.makeText(this, getString(R.string.password_length_error), Toast.LENGTH_SHORT)
                .show()
            return
        }
        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            Toast.makeText(this, getString(R.string.enter_valid_email), Toast.LENGTH_SHORT).show()
            return
        }

        SecurePreferences.saveCredentials(this, email, password)
        Toast.makeText(this, getString(R.string.login_success), Toast.LENGTH_SHORT).show()
        navigateToHome()
    }

    private fun navigateToHome() {
        val intent = Intent(this, HomeActivity::class.java)
        startActivity(intent)
        finish()
    }

    //checking if previously logged in
    private fun isUserLoggedIn(): Boolean {
        val (email, password) = SecurePreferences.getCredentials(this)
        return !email.isNullOrEmpty() && !password.isNullOrEmpty()
    }
}

