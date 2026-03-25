package com.example.poc8_security_testcases

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import junit.framework.TestCase.assertEquals
import junit.framework.TestCase.assertNull
import org.junit.Before
import org.junit.Test

class SecurePreferencesTest {
    private lateinit var context: Context

    @Before
    fun setUp() {
        context = ApplicationProvider.getApplicationContext()
        SecurePreferences.clearAllData(context)
    }

    @Test
    fun testSaveAndRetrieveCredentialsFunction() {
        SecurePreferences.saveCredentials(context, "suleman@gmail.com", "123456789")

        val (email, password) = SecurePreferences.getCredentials(context)

        assertEquals("suleman@gmail.com", email)
        assertEquals("123456789", password)
    }

    @Test
    fun testDeleteCredentialsFunction() {
        SecurePreferences.saveCredentials(context, "suleman@gmail.com", "123456789")
        SecurePreferences.deleteCredentials(context)

        val (email, password) = SecurePreferences.getCredentials(context)

        assertNull(email)
        assertNull(password)
    }

    @Test
    fun testClearAllDataFunction() {
        SecurePreferences.saveCredentials(context, "suleman@gmail.com", "123456789")
        SecurePreferences.clearAllData(context)

        val (email, password) = SecurePreferences.getCredentials(context)

        assertNull(email)
        assertNull(password)
    }
}