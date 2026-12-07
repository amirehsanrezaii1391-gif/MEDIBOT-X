
package com.medibotx.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color(0xFFF2F7FC)
                ) {
                    Column(
                        modifier = Modifier.fillMaxSize().padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            "MEDIBOT X",
                            fontSize = 32.sp,
                            color = Color(0xFF12345A)
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Text("سامانه هوشمند مدیریت بیمارستان")
                        Spacer(modifier = Modifier.height(24.dp))
                        Button(onClick = {}) {
                            Text("ورود به سامانه")
                        }
                    }
                }
            }
        }
    }
}
