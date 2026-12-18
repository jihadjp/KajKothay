package com.jihadjpbd.mykmp.shared.ui.auth

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.jihadjpbd.mykmp.shared.components.KajKothayTextField
import com.jihadjpbd.mykmp.shared.components.PrimaryButton
import com.jihadjpbd.mykmp.shared.components.SecondaryButton
import com.jihadjpbd.mykmp.shared.theme.KajKothayTheme

@Composable
fun LoginScreen(
    onNavigateToOTP: () -> Unit,
    onNavigateToHome: () -> Unit,
    viewModel: AuthViewModel? = null
) {
    var phone by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    val uiState by viewModel?.uiState?.collectAsState() ?: remember { mutableStateOf(AuthUiState.Idle) }

    LaunchedEffect(uiState) {
        when (uiState) {
            is AuthUiState.Success -> onNavigateToHome()
            is AuthUiState.OtpSent -> onNavigateToOTP()
            else -> {}
        }
    }

    Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Box(modifier = Modifier.fillMaxSize().padding(16.dp)) {
            Column(modifier = Modifier.align(Alignment.Center)) {
                Text(
                    text = "স্বাগতম!",
                    style = MaterialTheme.typography.displayMedium,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = "আপনার একাউন্টে লগইন করুন",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 4.dp)
                )

                KajKothayTextField(
                    value = phone,
                    onValueChange = { phone = it },
                    label = "মোবাইল নম্বর / Mobile Number",
                    modifier = Modifier.padding(top = 24.dp)
                )

                KajKothayTextField(
                    value = password,
                    onValueChange = { password = it },
                    label = "পাসওয়ার্ড / Password",
                    modifier = Modifier.padding(top = 12.dp)
                )

                if (uiState is AuthUiState.Error) {
                    Text(
                        text = (uiState as AuthUiState.Error).message,
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(top = 8.dp)
                    )
                }

                if (uiState is AuthUiState.Loading) {
                    CircularProgressIndicator(
                        modifier = Modifier.align(Alignment.CenterHorizontally).padding(top = 16.dp)
                    )
                } else {
                    PrimaryButton(
                        text = "লগইন / Login",
                        onClick = {
                            if (viewModel != null) {
                                viewModel.login(phone, password)
                            } else {
                                onNavigateToOTP()
                            }
                        },
                        modifier = Modifier.padding(top = 16.dp)
                    )
                }

                Text(
                    text = "অথবা / OR",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.align(Alignment.CenterHorizontally).padding(vertical = 16.dp)
                )

                SecondaryButton(text = "নতুন একাউন্ট তৈরি করুন", onClick = {
                    if (viewModel != null && phone.isNotBlank()) {
                        viewModel.requestOtp(phone)
                    } else {
                        onNavigateToOTP()
                    }
                })
            }

            TextButton(
                onClick = onNavigateToHome,
                modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 16.dp)
            ) {
                Text("এড়িয়ে যান / Skip", color = MaterialTheme.colorScheme.primary)
            }
        }
    }
}

@Preview
@Composable
fun LoginScreenLightPreview() {
    KajKothayTheme(darkTheme = false) {
        LoginScreen(
            onNavigateToOTP = {},
            onNavigateToHome = {}
        )
    }
}

@Preview
@Composable
fun LoginScreenDarkPreview() {
    KajKothayTheme(darkTheme = true) {
        LoginScreen(
            onNavigateToOTP = {},
            onNavigateToHome = {}
        )
    }
}
