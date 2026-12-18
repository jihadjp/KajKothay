package com.jihadjpbd.mykmp.shared.data.storage

import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

class LocalDataStorage(
    private val appPrefs: AppPreferencesStorage = AppPreferencesStorage()
) {
    private val json = Json { ignoreUnknownKeys = true }

    // Bookmarks Persistence
    fun getBookmarkedServiceIds(): Set<String> {
        val raw = appPrefs.getString("bookmarked_ids") ?: return emptySet()
        return try {
            json.decodeFromString<Set<String>>(raw)
        } catch (e: Exception) {
            emptySet()
        }
    }

    fun toggleBookmark(serviceId: String): Boolean {
        val current = getBookmarkedServiceIds().toMutableSet()
        val isBookmarkedNow = if (current.contains(serviceId)) {
            current.remove(serviceId)
            false
        } else {
            current.add(serviceId)
            true
        }
        appPrefs.saveString("bookmarked_ids", json.encodeToString(current))
        return isBookmarkedNow
    }

    fun isBookmarked(serviceId: String): Boolean {
        return getBookmarkedServiceIds().contains(serviceId)
    }

    // Document Checklist Prepared Progress Persistence
    fun getCheckedDocumentIds(serviceId: String): Set<String> {
        val raw = appPrefs.getString("checklist_doc_$serviceId") ?: return emptySet()
        return try {
            json.decodeFromString<Set<String>>(raw)
        } catch (e: Exception) {
            emptySet()
        }
    }

    fun toggleDocumentCheck(serviceId: String, documentId: String): Set<String> {
        val current = getCheckedDocumentIds(serviceId).toMutableSet()
        if (current.contains(documentId)) {
            current.remove(documentId)
        } else {
            current.add(documentId)
        }
        appPrefs.saveString("checklist_doc_$serviceId", json.encodeToString(current))
        return current
    }

    // Cached Backend API Data Persistence (for Offline First)
    fun saveCachedData(key: String, dataJson: String) {
        appPrefs.saveString("cache_$key", dataJson)
    }

    fun getCachedData(key: String): String? {
        return appPrefs.getString("cache_$key")
    }
}
