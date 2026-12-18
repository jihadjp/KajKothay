package com.jihadjpbd.mykmp.shared.ui.services

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.jihadjpbd.mykmp.shared.components.PrimaryButton
import com.jihadjpbd.mykmp.shared.components.SecondaryButton
import com.jihadjpbd.mykmp.shared.theme.KajKothayTheme

@Composable
fun ServiceDetailsScreen(
    onBack: () -> Unit,
    onNavigateToChecklist: () -> Unit
) {
    val uriHandler = LocalUriHandler.current

    Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            Text(
                text = " পাসপোর্ট করার নিয়ম (e-Passport Process)",
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = "পাসপোর্ট ও ইমিগ্রেশন অধিদপ্তর (Department of Immigration & Passports)",
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(bottom = 12.dp)
            )

            // Verification Notice Badge
            Text(
                text = "✓ যাচাইকৃত সরকারী তথ্য (Verified Govt Data) — সর্বশেষ যাচাই: ২০২৬",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.secondary,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            Text(
                text = "প্রক্রিয়ার বিবরণ:\n১. epassport.gov.bd পোর্টালে অনলাইন আবেদন ফরম পূরণ\n২. প্রয়োজনীয় ফি জমাদান\n৩. পাসপোর্ট অফিসে বায়োমেট্রিক ও ছবি প্রদান",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            Text(
                text = "সরকারী ফি: ৳৫,৭৫০ (৪৮ পৃষ্ঠা, ৫ বছর মেয়াদী)",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.padding(bottom = 8.dp)
            )

            Text(
                text = "আনুমানিক সময়: ১৫-২১ কার্যদিবস",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            // Citizen Notice Disclaimer
            Text(
                text = "বিজ্ঞপ্তি: KajKothay একটি স্বাধীন নাগরিক সহায়ক প্ল্যাটফর্ম। এটি কোনো সরকারী আবেদন জমা নেয় না। আপনার আবেদন প্রস্তুতি কেবল আপনার ব্যক্তিগত ট্র্যাকিংয়ের জন্য।",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.outline,
                modifier = Modifier.padding(bottom = 20.dp)
            )

            PrimaryButton(
                text = "ডকুমেন্ট চেকলিস্ট প্রস্তুত করুন",
                onClick = onNavigateToChecklist,
                modifier = Modifier.padding(bottom = 12.dp)
            )

            SecondaryButton(
                text = "সরকারী পোর্টালে যান (Official Application Portal)",
                onClick = {
                    try {
                        uriHandler.openUri("https://epassport.gov.bd")
                    } catch (e: Exception) {}
                }
            )

            Spacer(modifier = Modifier.height(24.dp))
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
