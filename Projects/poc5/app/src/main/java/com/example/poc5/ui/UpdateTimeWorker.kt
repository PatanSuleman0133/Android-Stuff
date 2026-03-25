import android.content.Context
import android.util.Log
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.delay
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class UpdateTimeWorker(context: Context, workerParams: WorkerParameters) : CoroutineWorker(context, workerParams) {

    override suspend fun doWork(): Result {
        var user = FirebaseAuth.getInstance().currentUser

        for (i in 1..5) {
            if (user != null) break
            delay(2000)
            user = FirebaseAuth.getInstance().currentUser
        }

        if (user == null) {
            Log.e("WorkManager", "No authenticated user found after retries!")
            return Result.failure()
        }

        val email = user.email?.replace(".", "_") ?: return Result.failure()

        val database = FirebaseDatabase.getInstance().getReference("timestamps")

        val updateData = mapOf("timestamp" to SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(Date()))

        return try {
            database.child(email).push().setValue(updateData).await()
            Log.d("WorkManager", "New timestamp added successfully for $email")
            Result.success()
        } catch (e: Exception) {
            Log.e("WorkManager", "Firebase update failed: ${e.message}")
            Result.retry()
        }
    }
}
