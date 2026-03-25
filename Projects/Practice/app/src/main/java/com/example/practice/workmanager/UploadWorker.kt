package com.example.practice.workmanager

import android.content.Context
import android.util.Log
import androidx.work.Worker
import androidx.work.WorkerParameters

class UploadWorker(context: Context, workerParams: WorkerParameters) : Worker(context, workerParams) {
    override fun doWork(): Result {
        // Simulating Upload Task (Replace this with actual logic)
        Log.d("WorkManager", "Background Task is Running ...")

        // If task is successful, return Result.success()
        return Result.success()
    }
}
