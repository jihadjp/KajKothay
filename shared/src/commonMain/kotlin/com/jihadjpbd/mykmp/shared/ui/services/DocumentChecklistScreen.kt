package com.jihadjpbd.mykmp.shared.ui.services

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.jihadjpbd.mykmp.shared.components.PrimaryButton
import com.jihadjpbd.mykmp.shared.preview.SampleData
import com.jihadjpbd.mykmp.shared.theme.KajKothayTheme

@Composable
fun DocumentChecklistScreen(
    onBack: () -> Unit,
    onNavigateToOffice: () -> Unit
) {
    val checkedStates = remember { mutableStateMapOf<String, Boolean>() }

    Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
            Text(
                text = "ডকুমেন্ট চেকলিস্ট (Document Checklist)",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            LazyColumn(modifier = Modifier.weight(1f)) {
                items(SampleData.sampleChecklist) { item ->
                    val isChecked = checkedStates[item] ?: false
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(vertical = 4.dp)
                    ) {
                        Checkbox(
                            checked = isChecked,
                            onCheckedChange = { checkedStates[item] = it }
                        )
                        Text(
                            text = item,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onBackground,
                            modifier = Modifier.padding(start = 8.dp)
                        )
                    }
                }
            }

            PrimaryButton(
                text = "সঠিক অফিস খুঁজে নিন (Find Office)",
                onClick = onNavigateToOffice,
                modifier = Modifier.padding(top = 16.dp)
            )
        }
    }
}

@Preview
@Composable
fun DocumentChecklistScreenLightPreview() {
    KajKothayTheme(darkTheme = false) {
        DocumentChecklistScreen(onBack = {}, onNavigateToOffice = {})
    }
}

@Preview
@Composable
fun DocumentChecklistScreenDarkPreview() {
    KajKothayTheme(darkTheme = true) {
        DocumentChecklistScreen(onBack = {}, onNavigateToOffice = {})
    }
}
