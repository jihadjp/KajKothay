package com.jihadjpbd.mykmp.shared.ui.profile

import androidx.lifecycle.ViewModel
import com.jihadjpbd.mykmp.shared.preview.JourneyItem
import com.jihadjpbd.mykmp.shared.preview.SampleData
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class JourneyViewModel : ViewModel() {
    private val _journeys = MutableStateFlow<List<JourneyItem>>(SampleData.sampleJourneys)
    val journeys: StateFlow<List<JourneyItem>> = _journeys.asStateFlow()

    fun addJourney(titleBn: String, titleEn: String) {
        val newItem = JourneyItem(
            id = "j_${DateNow()}",
            titleBn = titleBn,
            titleEn = titleEn,
            stepTextBn = "ধাপ ১ / ৫ (নথি প্রস্তুতি)",
            stepTextEn = "Step 1 / 5 (Preparing Docs)",
            dateText = "আজ"
        )
        _journeys.value = _journeys.value + newItem
    }

    private fun DateNow(): Long = 1700000000000L
}
