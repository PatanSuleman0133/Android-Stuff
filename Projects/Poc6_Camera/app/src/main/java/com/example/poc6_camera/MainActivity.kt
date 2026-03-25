package com.example.poc6_camera

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.poc6_camera.camera.CameraActivity
import com.google.firebase.messaging.FirebaseMessaging


class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        getFCMToken()


        val btn: Button? = findViewById(R.id.camNav)
        btn?.setOnClickListener() {
            CameraNavigation()
        }
    }

//    override fun onStart() {
//        super.onStart()
//        getFCMToken()
//    }

    private fun CameraNavigation() {
        val intent = Intent(this, CameraActivity::class.java)
        startActivity(intent)
    }

    private fun getFCMToken() {
        FirebaseMessaging.getInstance().token.addOnCompleteListener { task ->
            if (!task.isSuccessful) {
                Log.w(
                    getString(R.string.log_fcm_token),
                    getString(R.string.fcm_fetch_failed),
                    task.exception
                )
                return@addOnCompleteListener
            }
            val token = task.result
            Log.d(getString(R.string.log_fcm_token), "Your Token: $token")
            Toast.makeText(this, getString(R.string.fcm_token_received), Toast.LENGTH_SHORT).show()
        }
    }

}

