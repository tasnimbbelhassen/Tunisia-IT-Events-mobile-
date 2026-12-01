
package com.itevents.mobile.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.itevents.mobile.ui.AuthViewModel
import com.itevents.mobile.ui.theme.Ink
import com.itevents.mobile.ui.theme.Line
import com.itevents.mobile.ui.theme.Muted
import com.itevents.mobile.ui.theme.Paper
import com.itevents.mobile.ui.theme.White

@Composable
fun RegisterScreen(
    onRegisterSuccess: () -> Unit,
    onNavigateToLogin: () -> Unit,
    authViewModel: AuthViewModel = viewModel()
) {
    val uiState by authViewModel.uiState.collectAsState()

    var fullName by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var validationError by remember { mutableStateOf<String?>(null) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Paper)
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.Center
        ) {

            Text(
                text = "JOIN THE COMMUNITY",
                color = Muted,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 2.sp
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Create your\naccount.",
                style = MaterialTheme.typography.displayLarge,
                color = Ink
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "Discover events, meet people and grow your tech network.",
                color = Muted,
                fontSize = 14.sp
            )

            Spacer(modifier = Modifier.height(28.dp))

            Text("Full name", color = Ink, fontWeight = FontWeight.SemiBold)

            Spacer(modifier = Modifier.height(6.dp))

            OutlinedTextField(
                value = fullName,
                onValueChange = {
                    fullName = it
                    validationError = null
                    authViewModel.clearError()
                },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Your full name") },
                singleLine = true,
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Ink,
                    unfocusedBorderColor = Line,
                    focusedContainerColor = White,
                    unfocusedContainerColor = White
                )
            )

            Spacer(modifier = Modifier.height(14.dp))

            Text("Email address", color = Ink, fontWeight = FontWeight.SemiBold)

            Spacer(modifier = Modifier.height(6.dp))

            OutlinedTextField(
                value = email,
                onValueChange = {
                    email = it
                    validationError = null
                    authViewModel.clearError()
                },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("example@email.com") },
                singleLine = true,
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Ink,
                    unfocusedBorderColor = Line,
                    focusedContainerColor = White,
                    unfocusedContainerColor = White
                )
            )

            Spacer(modifier = Modifier.height(14.dp))

            Text("Password", color = Ink, fontWeight = FontWeight.SemiBold)

            Spacer(modifier = Modifier.height(6.dp))

            OutlinedTextField(
                value = password,
                onValueChange = {
                    password = it
                    validationError = null
                    authViewModel.clearError()
                },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Create a password") },
                visualTransformation = PasswordVisualTransformation(),
                singleLine = true,
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Ink,
                    unfocusedBorderColor = Line,
                    focusedContainerColor = White,
                    unfocusedContainerColor = White
                )
            )

            Spacer(modifier = Modifier.height(14.dp))

            Text("Confirm password", color = Ink, fontWeight = FontWeight.SemiBold)

            Spacer(modifier = Modifier.height(6.dp))

            OutlinedTextField(
                value = confirmPassword,
                onValueChange = {
                    confirmPassword = it
                    validationError = null
                },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Repeat your password") },
                visualTransformation = PasswordVisualTransformation(),
                singleLine = true,
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Ink,
                    unfocusedBorderColor = Line,
                    focusedContainerColor = White,
                    unfocusedContainerColor = White
                )
            )

            val displayedError = validationError ?: uiState.error

            if (displayedError != null) {
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = displayedError,
                    color = MaterialTheme.colorScheme.error,
                    fontSize = 13.sp
                )
            }

            Spacer(modifier = Modifier.height(22.dp))

            Button(
                onClick = {
                    validationError = when {
                        fullName.isBlank() -> "Please enter your full name"
                        email.isBlank() -> "Please enter your email"
                        !android.util.Patterns.EMAIL_ADDRESS.matcher(email.trim()).matches() ->
                            "Please enter a valid email address"
                        password.length < 8 -> "Password must contain at least 8 characters"
                        password != confirmPassword -> "Passwords do not match"
                        else -> null
                    }

                    if (validationError == null) {
                        authViewModel.register(
                            fullName.trim(),
                            email.trim(),
                            password
                        )
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),
                enabled = !uiState.isLoading,
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Ink,
                    contentColor = White
                )
            ) {
                if (uiState.isLoading) {
                    CircularProgressIndicator(
                        color = White,
                        strokeWidth = 2.dp
                    )
                } else {
                    Text(
                        "Create account",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            TextButton(
                onClick = onNavigateToLogin,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            ) {
                Text("Already have an account? Sign in", color = Ink)
            }
        }
    }

    if (uiState.isAuthenticated) {
        androidx.compose.runtime.LaunchedEffect(uiState.user) {
            onRegisterSuccess()
        }
    }
}
