package com.example.poc8_security_testcases

import android.content.Context
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey

object SecurePreferences {
    private const val PREFS_NAME = "secure_prefs"
    private const val KEY_EMAIL = "key_email"
    private const val KEY_PASSWORD = "key_password"

    private fun getSecurePrefs(context: Context) =
        EncryptedSharedPreferences.create(
            context,
            PREFS_NAME,
            MasterKey.Builder(context)
                .setKeyScheme(MasterKey.KeyScheme.AES256_GCM)
                .build(),
            EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
            EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
        )


    fun saveCredentials(context: Context, email: String, password: String) {
        val prefs = getSecurePrefs(context)
        prefs.edit()
            .putString(KEY_EMAIL, email)
            .putString(KEY_PASSWORD, password)
            .apply()
    }

    fun getCredentials(context: Context): Pair<String?, String?> {
        val prefs = getSecurePrefs(context)
        val email = prefs.getString(KEY_EMAIL, null)
        val password = prefs.getString(KEY_PASSWORD, null)
        return Pair(email, password)
    }

    fun deleteCredentials(context: Context) {
        val prefs = getSecurePrefs(context)
        prefs.edit()
            .remove(KEY_EMAIL)
            .remove(KEY_PASSWORD)
            .apply()
    }

    fun clearAllData(context: Context) {
        val prefs = getSecurePrefs(context)
        prefs.edit().clear().apply()
    }
}
