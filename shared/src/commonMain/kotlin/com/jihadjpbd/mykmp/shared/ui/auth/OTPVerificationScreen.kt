package com.jihadjpbd.mykmp.shared.ui.auth

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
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
import com.jihadjpbd.mykmp.shared.theme.KajKothayTheme

@Composable
fun OTPVerificationScreen(
    onNavigateToHome: () -> Unit,
    phone: String = "",
    viewModel: AuthViewModel? = null
) {
    var code by remember { mutableStateOf("") }
    val uiState by viewModel?.uiState?.collectAsState() ?: remember { mutableStateOf(AuthUiState.Idle) }

    LaunchedEffect(uiState) {
        if (uiState is AuthUiState.Success) {
            onNavigateToHome()
        }
    }

    Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Box(modifier = Modifier.fillMaxSize().padding(16.dp)) {
            Column(modifier = Modifier.align(Alignment.Center)) {
                Text(
                    text = "OTP Verification",
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = "আপনার মোবাইলে পাঠানো OTP কোডটি লিখুন",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 8.dp)
                )

                KajKothayTextField(
                    value = code,
                    onValueChange = { code = it },
                    label = "OTP Code (e.g. 123456)",
                    modifier = Modifier.padding(top = 24.dp)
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
                        text = "যাচাই করুন / Verify",
                        onClick = {
                            if (viewModel != null) {
                                viewModel.verifyOtp(phone, code)
                            } else {
                                onNavigateToHome()
                            }
                        },
                        modifier = Modifier.padding(top = 32.dp)
                    )
                }
            }
        }
    }
}

@Preview
@Composable
fun OTPVerificationScreenLightPreview() {
    KajKothayTheme(darkTheme = false) {
        OTPVerificationScreen(onNavigateToHome = {})
    }
}

@Preview
@Composable
fun OTPVerificationScreenDarkPreview() {
    KajKothayTheme(darkTheme = true) {
        OTPVerificationScreen(onNavigateToHome = {})
    }
}
