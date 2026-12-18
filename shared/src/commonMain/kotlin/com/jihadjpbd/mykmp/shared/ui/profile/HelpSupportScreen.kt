package com.jihadjpbd.mykmp.shared.ui.profile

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
import com.jihadjpbd.mykmp.shared.components.SecondaryButton
import com.jihadjpbd.mykmp.shared.theme.KajKothayTheme

@Composable
fun HelpSupportScreen(onBack: () -> Unit) {
    Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
            Text(
                text = "সহায়তা ও সাপোর্ট (Help & Support)",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            SecondaryButton(text = "সাধারণ প্রশ্ন (FAQ)", onClick = {}, modifier = Modifier.padding(vertical = 4.dp))
            SecondaryButton(text = "যোগাযোগ করুন (Contact Us)", onClick = {}, modifier = Modifier.padding(vertical = 4.dp))
            SecondaryButton(text = "সমস্যা রিপোর্ট করুন (Report Issue)", onClick = {}, modifier = Modifier.padding(vertical = 4.dp))
        }
    }
}

@Preview
@Composable
fun HelpSupportScreenLightPreview() {
    KajKothayTheme(darkTheme = false) {
        HelpSupportScreen(onBack = {})
    }
}

@Preview
@Composable
fun HelpSupportScreenDarkPreview() {
    KajKothayTheme(darkTheme = true) {
        HelpSupportScreen(onBack = {})
    }
}
