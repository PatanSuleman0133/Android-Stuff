package com.example.poc7_jetpack

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.ViewModelProvider
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.example.poc7_jetpack.database.AppDatabase
import com.example.poc7_jetpack.navigations.NavigationStack
import com.example.poc7_jetpack.ui.theme.Poc7_jetpackTheme
import com.example.poc7_jetpack.viewmodel.UserViewModel
import com.example.poc7_jetpack.viewmodel.UserViewModelFactory

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val database = AppDatabase.getDatabase(this)

        val userViewModel = ViewModelProvider(
            this,
            UserViewModelFactory(database.userDao())
        ).get(UserViewModel::class.java)

        userViewModel.fetchAndStoreUsers()

        setContent {
            val navController = rememberNavController()
            val isDarkTheme = rememberSaveable { mutableStateOf(false) }

            Poc7_jetpackTheme(darkTheme = isDarkTheme.value) {
                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->
                    NavigationStack(
                        navController = navController,
                        userViewModel = userViewModel,
                        isDarkTheme = isDarkTheme.value,
                        onThemeToggle = { isDarkTheme.value = !isDarkTheme.value },
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}


