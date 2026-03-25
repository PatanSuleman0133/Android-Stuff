package com.example.practice.security

import android.content.Context
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey

object SecurePreferences {
    private fun getSecurePrefs(context: Context) =
        EncryptedSharedPreferences.create(
            context,
            "secure_prefs",
            MasterKey.Builder(context)
                .setKeyScheme(MasterKey.KeyScheme.AES256_GCM)
                .build(),
            EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
            EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
        )

    fun saveData(context: Context, key: String, value: String) {
        val prefs = getSecurePrefs(context)
        prefs.edit().putString(key, value).apply()
    }

    fun getData(context: Context, key: String): String? {
        val prefs = getSecurePrefs(context)
        return prefs.getString(key, null)
    }

    fun deleteData(context: Context, key: String) {
        val prefs = getSecurePrefs(context)
        prefs.edit().remove(key).apply()
    }
}