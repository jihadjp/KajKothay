package com.jihadjpbd.mykmp.shared.ui.services

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.jihadjpbd.mykmp.shared.components.PrimaryButton
import com.jihadjpbd.mykmp.shared.theme.KajKothayTheme

@Composable
fun ServiceDetailsScreen(
    onBack: () -> Unit,
    onNavigateToChecklist: () -> Unit
) {
    Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
            Text(
                text = " পাসপোর্ট করার নিয়ম",
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = "Passport Application Process",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            Text(
                text = "বিবরণ:\n১. যোগ্যতা\n২. প্রয়োজনীয় কাগজপত্র\n৩. আবেদন সম্মতি",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.padding(bottom = 24.dp)
            )

            PrimaryButton(
                text = "ডকুমেন্ট চেকলিস্ট তৈরি করুন",
                onClick = onNavigateToChecklist,
                modifier = Modifier.padding(top = 16.dp)
            )
        }
    }
}

@Preview
@Composable
fun ServiceDetailsScreenLightPreview() {
    KajKothayTheme(darkTheme = false) {
        ServiceDetailsScreen(onBack = {}, onNavigateToChecklist = {})
    }
}

@Preview
@Composable
fun ServiceDetailsScreenDarkPreview() {
    KajKothayTheme(darkTheme = true) {
        ServiceDetailsScreen(onBack = {}, onNavigateToChecklist = {})
    }
}
