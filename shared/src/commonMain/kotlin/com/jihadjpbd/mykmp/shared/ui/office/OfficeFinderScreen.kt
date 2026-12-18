package com.jihadjpbd.mykmp.shared.ui.office

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.jihadjpbd.mykmp.shared.components.ServiceCard
import com.jihadjpbd.mykmp.shared.preview.SampleData
import com.jihadjpbd.mykmp.shared.theme.KajKothayTheme

@Composable
fun OfficeFinderScreen(
    onBack: () -> Unit,
    onNavigateToDetails: () -> Unit
) {
    Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
            Text(
                text = "অফিস খুঁজুন (Office Finder)",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = "বিভাগ, জেলা ও উপজেলা নির্বাচন করুন",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            LazyColumn {
                items(SampleData.sampleOffices) { office ->
                    ServiceCard(
                        title = office.nameBn,
                        subtitle = "${office.phone} | ${office.addressBn}",
                        onClick = onNavigateToDetails,
                        modifier = Modifier.padding(vertical = 6.dp)
                    )
                }
            }
        }
    }
}

@Preview
@Composable
fun OfficeFinderScreenLightPreview() {
    KajKothayTheme(darkTheme = false) {
        OfficeFinderScreen(onBack = {}, onNavigateToDetails = {})
    }
}

@Preview
@Composable
fun OfficeFinderScreenDarkPreview() {
    KajKothayTheme(darkTheme = true) {
        OfficeFinderScreen(onBack = {}, onNavigateToDetails = {})
    }
}
