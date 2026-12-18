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
fun MyJourneysScreen() {
    Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
            Text(
                text = "আমার যাত্রাসমূহ (My Journeys)",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(bottom = 4.dp)
            )

            Text(
                text = "বিজ্ঞপ্তি: এটি নাগরিক ব্যক্তিগত সেবা প্রস্তুতি ট্র্যাকার। এটি কোনো সরকারী অফিশিয়াল সিস্টেমে সরাসরি ট্র্যাকিং নয়।",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.outline,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            LazyColumn {
                items(SampleData.sampleJourneys) { journey ->
                    ServiceCard(
                        title = journey.titleBn,
                        subtitle = "${journey.stepTextBn} • ${journey.dateText}",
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
fun MyJourneysScreenLightPreview() {
    KajKothayTheme(darkTheme = false) {
        MyJourneysScreen()
    }
}

@Preview
@Composable
fun MyJourneysScreenDarkPreview() {
    KajKothayTheme(darkTheme = true) {
        MyJourneysScreen()
    }
}
