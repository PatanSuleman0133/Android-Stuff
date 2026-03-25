package com.example.custom_theme_jetpack

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.custom_theme_jetpack.ui.theme.Custom_theme_jetPackTheme
import androidx.compose.runtime.*
import androidx.compose.ui.res.stringResource

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            var isDarkTheme by rememberSaveable { mutableStateOf(false) } // 🔥 Theme state

            Custom_theme_jetPackTheme(darkTheme = isDarkTheme) { // Apply selected theme
                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->
                    ThemeSwitcherScreen(
                        isDarkTheme = isDarkTheme,
                        onThemeToggle = { isDarkTheme = !isDarkTheme }, // Toggle theme
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun ThemeSwitcherScreen(isDarkTheme: Boolean, onThemeToggle: () -> Unit, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            //text = if (isDarkTheme) "Dark Theme" else "Light Theme",// hardcodded strings
            text= if (isDarkTheme) stringResource(R.string.Dark_theme) else stringResource(R.string.Ligth_theme),
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = onThemeToggle) { // 🔥 Switch theme on button click
            //Text("Switch Theme") //Hardcoded string
            Text(stringResource(R.string.Switch_theme))
        }
    }
}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Custom_theme_jetPackTheme(darkTheme = false) { // Preview with Light mode
        ThemeSwitcherScreen(isDarkTheme = false, onThemeToggle = {})
    }
}