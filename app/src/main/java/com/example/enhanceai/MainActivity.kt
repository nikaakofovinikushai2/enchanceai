package com.example.enhanceai

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    AppHomeScreen()
                }
            }
        }
    }
}

@Composable
fun AppHomeScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("EnhanceAI", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(20.dp))
        Button(onClick = {}) { Text("ხარისხის გაუმჯობესება") }
        Spacer(modifier = Modifier.height(10.dp))
        Button(onClick = {}) { Text("ობიექტის ამოშლა") }
        Spacer(modifier = Modifier.height(10.dp))
        Button(onClick = {}) { Text("ფოტოების გაერთიანება") }
    }
}
