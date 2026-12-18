package com.jihadjpbd.mykmp.shared.ui.office

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.jihadjpbd.mykmp.shared.components.PrimaryButton
import com.jihadjpbd.mykmp.shared.theme.KajKothayTheme

@Composable
fun OfficeDetailsScreen(
    onBack: () -> Unit
) {
    Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
            Text(
                text = "জেলা প্রশাসকের কার্যালয়, ঢাকা",
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = "ঠিকানা: ঢাকা\nফোন: ০২-৯৬৬১১১১\nসেবা সমূহ: ১৬+ টি",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.padding(top = 12.dp, bottom = 24.dp)
            )

            PrimaryButton(
                text = "স্থানচিত্র দেখুন (Get Directions)",
                onClick = {},
                modifier = Modifier.padding(top = 16.dp)
            )
        }
    }
}

@Preview
@Composable
fun OfficeDetailsScreenLightPreview() {
    KajKothayTheme(darkTheme = false) {
        OfficeDetailsScreen(onBack = {})
    }
}

@Preview
@Composable
fun OfficeDetailsScreenDarkPreview() {
    KajKothayTheme(darkTheme = true) {
        OfficeDetailsScreen(onBack = {})
    }
}
