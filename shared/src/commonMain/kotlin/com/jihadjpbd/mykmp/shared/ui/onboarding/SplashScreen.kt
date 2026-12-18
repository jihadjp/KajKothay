package com.jihadjpbd.mykmp.shared.ui.onboarding

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.jihadjpbd.mykmp.shared.theme.KajKothayTheme
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(onNavigateToOnboarding: () -> Unit) {
    LaunchedEffect(Unit) {
        delay(1500)
        onNavigateToOnboarding()
    }
    SplashScreenContent()
}

@Composable
fun SplashScreenContent() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentAlignment = Alignment.Center
    ) {
        Text("KajKothay", style = MaterialTheme.typography.displayLarge, color = MaterialTheme.colorScheme.primary)
    }
}

@Preview
@Composable
fun SplashScreenLightPreview() {
    KajKothayTheme(darkTheme = false) {
        SplashScreenContent()
    }
}

@Preview
@Composable
fun SplashScreenDarkPreview() {
    KajKothayTheme(darkTheme = true) {
        SplashScreenContent()
    }
}
