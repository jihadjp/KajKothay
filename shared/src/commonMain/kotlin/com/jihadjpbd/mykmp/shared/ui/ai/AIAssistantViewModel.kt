package com.jihadjpbd.mykmp.shared.ui.ai

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jihadjpbd.mykmp.shared.data.models.ApiResponse
import com.jihadjpbd.mykmp.shared.network.KtorClient
import io.ktor.client.call.*
import io.ktor.client.request.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.serialization.Serializable

@Serializable
data class AiChatMessageDto(
    val sender: String, // "user" or "assistant"
    val text: String,
    val grounded: Boolean = true,
    val officialUrl: String? = null,
    val serviceTitle: String? = null
)

@Serializable
data class AiChatResponseDto(
    val answer: String,
    val grounded: Boolean = true,
    val relevantServices: List<AiServiceRefDto> = emptyList(),
    val followUps: List<String> = emptyList(),
    val disclaimer: String? = null
)

@Serializable
data class AiServiceRefDto(
    val id: Long,
    val code: String,
    val title_bn: String,
    val title_en: String,
    val official_url: String? = null
)

class AIAssistantViewModel : ViewModel() {
    private val client = KtorClient.client

    private val _messages = MutableStateFlow<List<AiChatMessageDto>>(
        listOf(
            AiChatMessageDto(
                sender = "assistant",
                text = "হ্যালো! আমি KajKothay নাগরিক সেবা সহকারী। আপনি যেকোনো সরকারী সেবা সম্পর্কিত প্রশ্ন জিজ্ঞাসা করতে পারেন।"
            )
        )
    )
    val messages: StateFlow<List<AiChatMessageDto>> = _messages.asStateFlow()

    private val _followUps = MutableStateFlow<List<String>>(
        listOf(
            "পাসপোর্ট করতে কী কী লাগবে? (Passport Requirements)",
            "জন্ম নিবন্ধন কীভাবে করব? (Birth Registration)",
            "এনআইডি তথ্য সংশোধন প্রক্রিয়া (NID Correction)"
        )
    )
    val followUps: StateFlow<List<String>> = _followUps.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    fun sendMessage(userText: String) {
        val clean = userText.trim()
        if (clean.isEmpty()) return

        // Append user message
        val userMsg = AiChatMessageDto(sender = "user", text = clean)
        _messages.value = _messages.value + userMsg

        viewModelScope.launch {
            _isLoading.value = true
            try {
                val response: ApiResponse<AiChatResponseDto> = client.post("/api/v1/ai/chat") {
                    setBody(mapOf("message" to clean))
                }.body()

                if (response.success && response.data != null) {
                    val data = response.data
                    val firstService = data.relevantServices.firstOrNull()

                    val assistantMsg = AiChatMessageDto(
                        sender = "assistant",
                        text = data.answer,
                        grounded = data.grounded,
                        officialUrl = firstService?.official_url,
                        serviceTitle = firstService?.title_bn
                    )

                    _messages.value = _messages.value + assistantMsg
                    if (data.followUps.isNotEmpty()) {
                        _followUps.value = data.followUps
                    }
                } else {
                    val fallbackMsg = AiChatMessageDto(
                        sender = "assistant",
                        text = "মাফ করবেন, সার্ভার থেকে কোনো যাচাইকৃত তথ্য পাওয়া যায়নি। অনুগ্রহ করে সুনির্দিষ্ট প্রশ্ন টাইপ করুন।"
                    )
                    _messages.value = _messages.value + fallbackMsg
                }
            } catch (e: Exception) {
                val errorMsg = AiChatMessageDto(
                    sender = "assistant",
                    text = "নেটওয়ার্ক সংযোগ ত্রুটি। অফলাইন সার্চ ব্যবহারের পরামর্শ দেয়া হচ্ছে।"
                )
                _messages.value = _messages.value + errorMsg
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun clearChat() {
        _messages.value = listOf(
            AiChatMessageDto(
                sender = "assistant",
                text = "চ্যাট হিস্ট্রি রিসেট করা হয়েছে। নতুন প্রশ্ন জিজ্ঞাসা করুন।"
            )
        )
    }
}
