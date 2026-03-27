package com.example.agrithings.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.tooling.preview.Preview
import com.example.agrithings.ui.theme.AGRITHINGSTheme

/**
 * Simple state host that launches the login form by default and allows users to
 * jump to the registration form when they tap the corresponding action.
 */
@Composable
fun AuthFlowScreen(
    onRegister: (name: String, email: String, password: String) -> Unit = { _, _, _ -> },
    onLogin: (email: String, password: String) -> Unit = { _, _ -> }
) {
    var showRegister by remember { mutableStateOf(false) }
    var isAuthenticated by remember { mutableStateOf(false) }

    when {
        isAuthenticated -> {
            DashboardScreen()
        }
        showRegister -> {
            RegisterScreen(
                onRegister = { name, email, password ->
                    onRegister(name, email, password)
                    isAuthenticated = true
                },
                onAlreadyHaveAccount = { showRegister = false }
            )
        }
        else -> {
            LoginScreen(
                onLogin = { email, password ->
                    onLogin(email, password)
                    isAuthenticated = true
                },
                onRegister = { showRegister = true }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun AuthFlowScreenPreview() {
    AGRITHINGSTheme {
        AuthFlowScreen()
    }
}
