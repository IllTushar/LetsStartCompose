package com.example.jetpackcompose.ui


import androidx.compose.foundation.clickable
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import com.example.jetpackcompose.ui.data_class.ScreenBClass


@Composable
fun HomeScreen(navController: NavHostController) {
    Text(text = "HomeScreen", modifier = Modifier.clickable {
        navController.navigate(ScreenBClass(name = "Tushar Gupta", age = 20))
    })
}