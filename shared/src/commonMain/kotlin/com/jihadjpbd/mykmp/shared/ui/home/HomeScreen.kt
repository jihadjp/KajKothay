package com.jihadjpbd.mykmp.shared.ui.home

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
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
import com.jihadjpbd.mykmp.shared.components.PrimaryButton
import com.jihadjpbd.mykmp.shared.components.ServiceCard
import com.jihadjpbd.mykmp.shared.preview.SampleData
import com.jihadjpbd.mykmp.shared.theme.KajKothayTheme

@Composable
fun HomeScreen(
    onNavigateToSearch: () -> Unit,
    onNavigateToService: () -> Unit
) {
    Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Column(modifier = Modifier.fillMaxSize()) {
            Text(
                text = "হ্যালো, রহমান!",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.padding(16.dp)
            )

            PrimaryButton(
                text = "আজ সেবা খুঁজুন...",
                onClick = onNavigateToSearch,
                modifier = Modifier.padding(horizontal = 16.dp)
            )

            Text(
                text = "জনপ্রিয় সেবা (Popular Services)",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.padding(16.dp)
            )

            LazyColumn(modifier = Modifier.fillMaxWidth()) {
                items(SampleData.sampleServices) { service ->
                    ServiceCard(
                        title = service.titleBn,
                        subtitle = service.subtitleBn,
                        onClick = onNavigateToService,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp)
                    )
                }
            }
        }
    }
}

@Preview
@Composable
fun HomeScreenLightPreview() {
    KajKothayTheme(darkTheme = false) {
        HomeScreen(
            onNavigateToSearch = {},
            onNavigateToService = {}
        )
    }
}

@Preview
@Composable
fun HomeScreenDarkPreview() {
    KajKothayTheme(darkTheme = true) {
        HomeScreen(
            onNavigateToSearch = {},
            onNavigateToService = {}
        )
    }
}
