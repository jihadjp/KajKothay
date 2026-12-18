package com.jihadjpbd.mykmp.shared.components

import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun KajKothayBottomNavBar(
    currentRoute: String?,
    onNavigateTo: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    NavigationBar(modifier = modifier) {
        // Simplified bottom nav with text instead of icons for now (pending resource setup)
        val items = listOf(
            "Home" to "home",
            "Services" to "categories", // We'll map Services to the Categories screen
            "My Journeys" to "my_journeys",
            "Profile" to "profile"
        )

        items.forEach { (label, route) ->
            NavigationBarItem(
                selected = currentRoute == route,
                onClick = { onNavigateTo(route) },
                label = { Text(label) },
                icon = { /* TODO Add icon based on route */ }
            )
        }
    }
}
