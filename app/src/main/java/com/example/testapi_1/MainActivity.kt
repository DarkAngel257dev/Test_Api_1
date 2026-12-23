package com.example.testapi_1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.testapi_1.screen.JuegosScreen

import com.example.testapi_1.ui.theme.TestAPI_1Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TestAPI_1Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    JuegosScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

