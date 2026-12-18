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
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.jihadjpbd.mykmp.shared.components.PrimaryButton
import com.jihadjpbd.mykmp.shared.components.ServiceCard
import com.jihadjpbd.mykmp.shared.preview.SampleData
import com.jihadjpbd.mykmp.shared.theme.KajKothayTheme
import com.jihadjpbd.mykmp.shared.ui.services.ServiceUiState
import com.jihadjpbd.mykmp.shared.ui.services.ServiceViewModel

@Composable
fun HomeScreen(
    onNavigateToSearch: () -> Unit,
    onNavigateToService: () -> Unit,
    viewModel: ServiceViewModel = ServiceViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Column(modifier = Modifier.fillMaxSize()) {
            Text(
                text = "হ্যালো, নাগরিক!",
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
                text = "যাচাইকৃত নাগরিক সেবা (Verified Citizen Services)",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.padding(16.dp)
            )

            when (val state = uiState) {
                is ServiceUiState.Loading -> {
                    Text(
                        text = "সেবা লোড করা হচ্ছে...",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(16.dp)
                    )
                }
                is ServiceUiState.Success -> {
                    LazyColumn(modifier = Modifier.fillMaxWidth()) {
                        items(state.services) { service ->
                            ServiceCard(
                                title = service.titleBn,
                                subtitle = service.subtitleBn,
                                onClick = onNavigateToService,
                                modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp)
                            )
                        }
                    }
                }
                is ServiceUiState.Error -> {
                    Text(
                        text = "ত্রুটি: ${state.message}",
                        color = MaterialTheme.colorScheme.error,
                        modifier = Modifier.padding(16.dp)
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
