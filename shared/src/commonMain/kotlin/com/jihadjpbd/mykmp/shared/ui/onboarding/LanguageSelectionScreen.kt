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
import com.jihadjpbd.mykmp.shared.components.SecondaryButton
import com.jihadjpbd.mykmp.shared.theme.KajKothayTheme

@Composable
fun LanguageSelectionScreen(onNavigateNext: () -> Unit) {
    Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Box(modifier = Modifier.fillMaxSize().padding(16.dp)) {
            Column(modifier = Modifier.align(Alignment.Center)) {
                Text(
                    text = "ভাষা নির্বাচন করুন",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = "Select Language",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                PrimaryButton(text = "বাংলা", onClick = {}, modifier = Modifier.padding(top = 16.dp))
                SecondaryButton(text = "English", onClick = {}, modifier = Modifier.padding(top = 8.dp))
            }

            PrimaryButton(
                text = "চালিয়ে যান / Continue",
                onClick = onNavigateNext,
                modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 32.dp)
            )
        }
    }
}

@Preview
@Composable
fun LanguageSelectionScreenLightPreview() {
    KajKothayTheme(darkTheme = false) {
        LanguageSelectionScreen(onNavigateNext = {})
    }
}

@Preview
@Composable
fun LanguageSelectionScreenDarkPreview() {
    KajKothayTheme(darkTheme = true) {
        LanguageSelectionScreen(onNavigateNext = {})
    }
}
