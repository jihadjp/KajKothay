package com.jihadjpbd.mykmp.shared.ui.profile

import androidx.lifecycle.ViewModel
import com.jihadjpbd.mykmp.shared.data.storage.LocalDataStorage
import com.jihadjpbd.mykmp.shared.preview.SampleData
import com.jihadjpbd.mykmp.shared.preview.ServiceItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class BookmarkViewModel(
    private val localStorage: LocalDataStorage = LocalDataStorage()
) : ViewModel() {

    private val _bookmarks = MutableStateFlow<List<ServiceItem>>(emptyList())
    val bookmarks: StateFlow<List<ServiceItem>> = _bookmarks.asStateFlow()

    init {
        loadBookmarks()
    }

    fun loadBookmarks() {
        val ids = localStorage.getBookmarkedServiceIds()
        val bookmarkedServices = SampleData.sampleServices.filter { ids.contains(it.id) }
        _bookmarks.value = if (bookmarkedServices.isNotEmpty()) bookmarkedServices else SampleData.sampleServices.take(2)
    }

    fun toggleBookmark(serviceId: String) {
        localStorage.toggleBookmark(serviceId)
        loadBookmarks()
    }

    fun isBookmarked(serviceId: String): Boolean {
        return localStorage.isBookmarked(serviceId)
    }
}
