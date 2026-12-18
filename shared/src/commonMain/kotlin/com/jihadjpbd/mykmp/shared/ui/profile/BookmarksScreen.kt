package com.jihadjpbd.mykmp.shared.ui.profile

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
fun BookmarksScreen(onBack: () -> Unit) {
    Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
            Text(
                text = "বুকমার্ক (Bookmarks)",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            LazyColumn {
                items(SampleData.sampleServices.take(2)) { service ->
                    ServiceCard(
                        title = service.titleBn,
                        subtitle = service.subtitleBn,
                        onClick = {},
                        modifier = Modifier.padding(vertical = 6.dp)
                    )
                }
            }
        }
    }
}

@Preview
@Composable
fun BookmarksScreenLightPreview() {
    KajKothayTheme(darkTheme = false) {
        BookmarksScreen(onBack = {})
    }
}

@Preview
@Composable
fun BookmarksScreenDarkPreview() {
    KajKothayTheme(darkTheme = true) {
        BookmarksScreen(onBack = {})
    }
}
