package com.example.mad_23012021007_assignment2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.mad_23012021007_assignment2.ui.theme.QueryQuillTheme
import com.example.mad_23012021007_assignment2.ui1.AppNavigation

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            QueryQuillTheme {
                AppNavigation()
            }
        }
    }
}
