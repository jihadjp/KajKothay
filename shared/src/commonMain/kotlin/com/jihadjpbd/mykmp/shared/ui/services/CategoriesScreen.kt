package com.jihadjpbd.mykmp.shared.ui.services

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
fun CategoriesScreen(
    onNavigateToService: () -> Unit
) {
    Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        LazyColumn(modifier = Modifier.fillMaxSize()) {
            item {
                Text(
                    text = "সেবা বিভাগসমূহ (Categories)",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onBackground,
                    modifier = Modifier.padding(16.dp)
                )
            }
            items(SampleData.sampleServices) { service ->
                ServiceCard(
                    title = service.titleBn,
                    subtitle = service.category,
                    onClick = onNavigateToService,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp)
                )
            }
        }
    }
}

@Preview
@Composable
fun CategoriesScreenLightPreview() {
    KajKothayTheme(darkTheme = false) {
        CategoriesScreen(onNavigateToService = {})
    }
}

@Preview
@Composable
fun CategoriesScreenDarkPreview() {
    KajKothayTheme(darkTheme = true) {
        CategoriesScreen(onNavigateToService = {})
    }
}
