package com.jihadjpbd.mykmp.shared.ui.profile
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.jihadjpbd.mykmp.shared.components.SecondaryButton
@Composable
fun ProfileScreen(
    onNavigateToNotifications: () -> Unit,
    onNavigateToBookmarks: () -> Unit,
    onNavigateToSettings: () -> Unit,
    onNavigateToHelp: () -> Unit
) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Rahman Ahmed", modifier = Modifier.padding(bottom = 16.dp))

        SecondaryButton(text = "Notifications", onClick = onNavigateToNotifications, modifier = Modifier.padding(vertical = 4.dp))
        SecondaryButton(text = "Bookmarks", onClick = onNavigateToBookmarks, modifier = Modifier.padding(vertical = 4.dp))
        SecondaryButton(text = "Settings", onClick = onNavigateToSettings, modifier = Modifier.padding(vertical = 4.dp))
        SecondaryButton(text = "Help & Support", onClick = onNavigateToHelp, modifier = Modifier.padding(vertical = 4.dp))
    }
}