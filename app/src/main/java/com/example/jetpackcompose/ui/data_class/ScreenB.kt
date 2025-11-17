package com.example.jetpackcompose.ui.data_class

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun ScreenB(name: String, age: Int) {
    Text(text = "Screen B name -> $name , age -> $age")
}