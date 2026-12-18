package com.jihadjpbd.mykmp.shared.ui.profile

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.jihadjpbd.mykmp.shared.components.SecondaryButton
import com.jihadjpbd.mykmp.shared.theme.KajKothayTheme
import com.jihadjpbd.mykmp.shared.ui.auth.AuthUiState
import com.jihadjpbd.mykmp.shared.ui.auth.AuthViewModel

@Composable
fun ProfileScreen(
    onNavigateToNotifications: () -> Unit,
    onNavigateToBookmarks: () -> Unit,
    onNavigateToSettings: () -> Unit,
    onNavigateToHelp: () -> Unit,
    viewModel: AuthViewModel? = null
) {
    val uiState by viewModel?.uiState?.collectAsState() ?: androidx.compose.runtime.remember {
        androidx.compose.runtime.mutableStateOf(AuthUiState.Idle)
    }

    val userName = if (uiState is AuthUiState.Success) {
        (uiState as AuthUiState.Success).user.fullName
    } else {
        "রহমান আহমেদ"
    }

    val userPhone = if (uiState is AuthUiState.Success) {
        (uiState as AuthUiState.Success).user.phone
    } else {
        "+880 1712 345678"
    }

    Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
            Text(
                text = userName,
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onBackground
            )
            Text(
                text = userPhone,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(bottom = 24.dp)
            )

            SecondaryButton(text = "নোটিফিকেশন (Notifications)", onClick = onNavigateToNotifications, modifier = Modifier.padding(vertical = 4.dp))
            SecondaryButton(text = "বুকমার্ক (Bookmarks)", onClick = onNavigateToBookmarks, modifier = Modifier.padding(vertical = 4.dp))
            SecondaryButton(text = "সেটিংস (Settings)", onClick = onNavigateToSettings, modifier = Modifier.padding(vertical = 4.dp))
            SecondaryButton(text = "সহায়তা ও সাপোর্ট (Help & Support)", onClick = onNavigateToHelp, modifier = Modifier.padding(vertical = 4.dp))

            if (viewModel != null) {
                SecondaryButton(
                    text = "লগআউট (Logout)",
                    onClick = { viewModel.logout() },
                    modifier = Modifier.padding(top = 16.dp)
                )
            }
        }
    }
}

@Preview
@Composable
fun ProfileScreenLightPreview() {
    KajKothayTheme(darkTheme = false) {
        ProfileScreen(
            onNavigateToNotifications = {},
            onNavigateToBookmarks = {},
            onNavigateToSettings = {},
            onNavigateToHelp = {}
        )
    }
}

@Preview
@Composable
fun ProfileScreenDarkPreview() {
    KajKothayTheme(darkTheme = true) {
        ProfileScreen(
            onNavigateToNotifications = {},
            onNavigateToBookmarks = {},
            onNavigateToSettings = {},
            onNavigateToHelp = {}
        )
    }
}
