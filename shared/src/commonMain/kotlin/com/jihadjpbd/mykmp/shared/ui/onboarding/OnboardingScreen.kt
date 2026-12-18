package com.jihadjpbd.mykmp.shared.ui.onboarding

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.jihadjpbd.mykmp.shared.components.PrimaryButton
import com.jihadjpbd.mykmp.shared.theme.KajKothayTheme

@Composable
fun OnboardingScreen(onNavigateNext: () -> Unit) {
    Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Box(modifier = Modifier.fillMaxSize().padding(16.dp)) {
            Column(modifier = Modifier.align(Alignment.Center)) {
                Text(
                    text = "সরকারি সেবা এখন হাতের মুঠোয়",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = "সহজে খুঁজুন, জানুন এবং সঠিকভাবে আবেদন করুন।",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }

            PrimaryButton(
                text = "পরবর্তী",
                onClick = onNavigateNext,
                modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 32.dp)
            )
        }
    }
}

@Preview
@Composable
fun OnboardingScreenLightPreview() {
    KajKothayTheme(darkTheme = false) {
        OnboardingScreen(onNavigateNext = {})
    }
}

@Preview
@Composable
fun OnboardingScreenDarkPreview() {
    KajKothayTheme(darkTheme = true) {
        OnboardingScreen(onNavigateNext = {})
    }
}
