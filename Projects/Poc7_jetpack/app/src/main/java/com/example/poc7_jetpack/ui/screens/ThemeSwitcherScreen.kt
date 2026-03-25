package com.example.poc7_jetpack.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.poc7_jetpack.R


@Composable
fun ThemeSwitcherScreen(
    isDarkTheme: Boolean,
    onThemeToggle: () -> Unit,
    modifier: Modifier = Modifier,
    navController: NavHostController,
) {
    val text = remember {
        mutableStateOf("")
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = stringResource(R.string.Heading),
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.Serif,
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = stringResource(R.string.Content),
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.Cursive,
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = stringResource(R.string.Content2),
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.Cursive,
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = if (isDarkTheme) stringResource(R.string.Dark_theme) else stringResource(R.string.Ligth_theme),
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
        )
        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = onThemeToggle) {
            Text(stringResource(R.string.Switch_theme))
        }
        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = { navController.navigate("userListScreen") }) {
            Text(stringResource(R.string.go_to_userslist))
        }
        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(value = text.value, onValueChange = {
            text.value = it
        },
            placeholder = { Text(stringResource(R.string.enter_text)) }
        )
        Spacer(modifier = Modifier.height(10.dp))

        Button(onClick = {
            navController.navigate("thirdScreen"+ "?text=${text.value}")
        }) {
            Text(stringResource(R.string.thirdScreen))
        }
    }
}




