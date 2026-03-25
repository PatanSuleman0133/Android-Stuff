package com.example.poc5.ui

import UpdateTimeWorker
import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import androidx.work.*
import com.example.poc5.R
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.google.firebase.auth.FirebaseAuth
import java.util.concurrent.TimeUnit

class MainActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        auth = FirebaseAuth.getInstance()
        if (auth.currentUser != null) {
            WorkManager.getInstance(this).enqueueUniqueWork(
                "OneTimeUpdateWorker",
                ExistingWorkPolicy.KEEP,
                OneTimeWorkRequest.from(UpdateTimeWorker::class.java)
            )
        }

        schedulePeriodicUpdates()

        val logoutButton: FloatingActionButton? = findViewById(R.id.logoutButton)

        logoutButton?.setOnClickListener {
            auth.signOut()
            LoginNavigation()
            finish()
        }
    }

    private fun LoginNavigation() {
        val intent = Intent(this, LoginActivity::class.java)
        startActivity(intent)
    }

    private fun schedulePeriodicUpdates() {
        val workManager = WorkManager.getInstance(this)

        workManager.getWorkInfosForUniqueWorkLiveData("UpdateTimeWorker")
            .observe(this) { workInfoList ->
                val hasActiveWorker = workInfoList.any {
                    it.state == WorkInfo.State.ENQUEUED ||
                            it.state == WorkInfo.State.RUNNING
                }

                if (!hasActiveWorker) {
                    val workRequest =
                        PeriodicWorkRequestBuilder<UpdateTimeWorker>(30, TimeUnit.MINUTES)
                            .setConstraints(
                                Constraints.Builder()
                                    .setRequiredNetworkType(NetworkType.CONNECTED)
                                    .build()
                            )
                            .build()

                    workManager.enqueueUniquePeriodicWork(
                        "UpdateTimeWorker",
                        ExistingPeriodicWorkPolicy.KEEP,
                        workRequest
                    )

                    Log.d("WorkManager", "Scheduled periodic work (16 min)")
                }
            }
    }
}
