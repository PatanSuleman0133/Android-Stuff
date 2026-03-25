package com.example.practice.workmanager

import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.work.*
import com.example.practice.R

class WorkManagerActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_work_manager)
        val btn:Button?=findViewById(R.id.startbtn)
        btn?.setOnClickListener {
            //constraints
            val constraints = Constraints.Builder()
                .setRequiredNetworkType(NetworkType.METERED)  // Wi-Fi only
                .setRequiresCharging(false)  // Device must be charging
                .setRequiresDeviceIdle(true) // Device must be idle
                .setRequiresStorageNotLow(false) // storage must not be low
                .setRequiresBatteryNotLow(false) // charging must not be low
                .build()

            val workRequest = OneTimeWorkRequest.Builder(UploadWorker::class.java)
                //adding constraints
                .setConstraints(constraints)
                .build()
            WorkManager.getInstance(this).enqueue(workRequest)
        }
    }
}