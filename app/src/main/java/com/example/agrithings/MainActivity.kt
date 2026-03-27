package com.example.agrithings

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.example.agrithings.ui.theme.AGRITHINGSTheme
import com.example.agrithings.ui.AuthFlowScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AGRITHINGSTheme {
                val context = LocalContext.current
                AuthFlowScreen(
                    onRegister = { name, email, _ ->
                        Toast.makeText(context, "Registered as $name ($email)", Toast.LENGTH_SHORT).show()
                    },
                    onLogin = { email, _ ->
                        Toast.makeText(context, "Welcome $email", Toast.LENGTH_SHORT).show()
                    }
                )
            }
        }
    }
}

// Removed Greeting and preview; app now shows the AuthFlowScreen entry UI.