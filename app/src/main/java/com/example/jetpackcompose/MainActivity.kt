package com.example.jetpackcompose

import android.os.Bundle


import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContent
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.jetpackcompose.ui.HomeScreen
import com.example.jetpackcompose.ui.data_class.ScreenB
import com.example.jetpackcompose.ui.data_class.ScreenBClass
import kotlinx.serialization.Serializable


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val navController = rememberNavController()
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(WindowInsets.safeDrawing.asPaddingValues())
            ) {
                NavHost(navController = navController, startDestination = Home) {
                    composable<Home> {
                        HomeScreen(navController)

                    }
                    composable<ScreenBClass> { backStackEntry ->
                        val args = backStackEntry.toRoute<ScreenBClass>()
                        ScreenB(name = args.name, age = args.age)
                    }
                }
            }
        }
    }
}

@Serializable
object Home



