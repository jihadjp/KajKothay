package com.jihadjpbd.mykmp.shared.ui.services

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.jihadjpbd.mykmp.shared.components.KajKothayTextField
import com.jihadjpbd.mykmp.shared.components.ServiceCard
import com.jihadjpbd.mykmp.shared.preview.SampleData
import com.jihadjpbd.mykmp.shared.theme.KajKothayTheme

@Composable
fun SearchScreen(
    onBack: () -> Unit,
    onNavigateToService: () -> Unit
) {
    var searchQuery by remember { mutableStateOf("") }

    Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
            Text(
                text = "সন্ধান করুন / Search Services",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onBackground
            )

            KajKothayTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                label = "সেবা খুঁজুন...",
                modifier = Modifier.padding(vertical = 16.dp)
            )

            LazyColumn {
                items(SampleData.sampleServices) { service ->
                    ServiceCard(
                        title = service.titleBn,
                        subtitle = service.subtitleBn,
                        onClick = onNavigateToService,
                        modifier = Modifier.padding(vertical = 6.dp)
                    )
                }
            }
        }
    }
}

@Preview
@Composable
fun SearchScreenLightPreview() {
    KajKothayTheme(darkTheme = false) {
        SearchScreen(onBack = {}, onNavigateToService = {})
    }
}

@Preview
@Composable
fun SearchScreenDarkPreview() {
    KajKothayTheme(darkTheme = true) {
        SearchScreen(onBack = {}, onNavigateToService = {})
    }
}
