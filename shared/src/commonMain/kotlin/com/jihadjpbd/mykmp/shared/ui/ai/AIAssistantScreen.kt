package com.jihadjpbd.mykmp.shared.ui.ai

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.jihadjpbd.mykmp.shared.components.PrimaryButton
import com.jihadjpbd.mykmp.shared.components.SecondaryButton
import com.jihadjpbd.mykmp.shared.theme.KajKothayTheme

@Composable
fun AIAssistantScreen(
    onBack: () -> Unit,
    onNavigateToService: () -> Unit,
    viewModel: AIAssistantViewModel = AIAssistantViewModel()
) {
    val messages by viewModel.messages.collectAsState()
    val followUps by viewModel.followUps.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()

    var inputText by remember { mutableStateOf("") }
    val uriHandler = LocalUriHandler.current
    val listState = rememberLazyListState()

    Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
            // Header
            Row(
                modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "স্মার্ট এআই সহকারী (AI Assistant)",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "যাচাইকৃত ডেটাবেস ভিত্তিক নাগরিক সেবা নির্দেশনা",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                SecondaryButton(
                    text = "রিসেট",
                    onClick = { viewModel.clearChat() }
                )
            }

            // Disclaimer Banner
            Text(
                text = "বিজ্ঞপ্তি: KajKothay AI একটি স্বাধীন তথ্যানুসন্ধান সহকারী। এটি কোনো সরকারী আবেদন জমা নেয় না।",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.outline,
                modifier = Modifier.padding(bottom = 12.dp)
            )

            // Chat Messages List
            LazyColumn(
                state = listState,
                modifier = Modifier.weight(1f).fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(messages) { msg ->
                    val isUser = msg.sender == "user"
                    Box(
                        modifier = Modifier.fillMaxWidth(),
                        contentAlignment = if (isUser) Alignment.CenterEnd else Alignment.CenterStart
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth(0.85f)
                                .background(
                                    color = if (isUser) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceVariant,
                                    shape = RoundedCornerShape(12.dp)
                                )
                                .padding(12.dp)
                        ) {
                            Text(
                                text = if (isUser) "আপনি (Citizen):" else "সহকারী (KajKothay AI):",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = if (isUser) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = msg.text,
                                style = MaterialTheme.typography.bodyMedium,
                                color = if (isUser) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurfaceVariant
                            )

                            if (!msg.officialUrl.isNullOrBlank()) {
                                Spacer(modifier = Modifier.height(8.dp))
                                SecondaryButton(
                                    text = "অফিসিয়াল পোর্টালে যান (Official Site)",
                                    onClick = {
                                        try {
                                            uriHandler.openUri(msg.officialUrl)
                                        } catch (e: Exception) {}
                                    }
                                )
                            }
                        }
                    }
                }

                if (isLoading) {
                    item {
                        Text(
                            text = "সহকারী তথ্য সন্ধান করছে...",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.secondary,
                            modifier = Modifier.padding(8.dp)
                        )
                    }
                }
            }

            // Follow-up Suggestions Pills
            if (followUps.isNotEmpty()) {
                Text(
                    text = "পরামর্শকৃত প্রশ্নসমূহ:",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 8.dp, bottom = 4.dp)
                )
                LazyColumn(modifier = Modifier.height(80.dp)) {
                    items(followUps) { fUp ->
                        SecondaryButton(
                            text = fUp,
                            onClick = { viewModel.sendMessage(fUp) },
                            modifier = Modifier.padding(vertical = 2.dp)
                        )
                    }
                }
            }

            // Input Bar
            Row(
                modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = inputText,
                    onValueChange = { inputText = it },
                    placeholder = { Text("আপনার প্রশ্ন টাইপ করুন...") },
                    modifier = Modifier.weight(1f).padding(end = 8.dp),
                    singleLine = true
                )

                PrimaryButton(
                    text = "পাঠান",
                    onClick = {
                        if (inputText.isNotBlank()) {
                            viewModel.sendMessage(inputText)
                            inputText = ""
                        }
                    }
                )
            }
        }
    }
}

@Preview
@Composable
fun AIAssistantScreenLightPreview() {
    KajKothayTheme(darkTheme = false) {
        AIAssistantScreen(onBack = {}, onNavigateToService = {})
    }
}
