package com.jihadjpbd.mykmp.shared.repository

import com.jihadjpbd.mykmp.shared.data.models.ApiResponse
import com.jihadjpbd.mykmp.shared.data.models.ApiServiceCategory
import com.jihadjpbd.mykmp.shared.data.models.ApiServiceDetail
import com.jihadjpbd.mykmp.shared.data.storage.LocalDataStorage
import com.jihadjpbd.mykmp.shared.network.KtorClient
import com.jihadjpbd.mykmp.shared.preview.SampleData
import com.jihadjpbd.mykmp.shared.preview.ServiceItem
import io.ktor.client.call.*
import io.ktor.client.request.*
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

class ServiceRepository(
    private val localStorage: LocalDataStorage = LocalDataStorage()
) {
    private val client = KtorClient.client
    private val json = Json { ignoreUnknownKeys = true }

    suspend fun getCategories(): Result<List<ApiServiceCategory>> {
        return try {
            val response: ApiResponse<List<ApiServiceCategory>> = client.get("/api/v1/categories").body()
            if (response.success && response.data != null) {
                localStorage.saveCachedData("categories", json.encodeToString(response.data))
                Result.success(response.data)
            } else {
                Result.success(getCachedOrFallbackCategories())
            }
        } catch (e: Exception) {
            Result.success(getCachedOrFallbackCategories())
        }
    }

    suspend fun getServices(search: String = "", categoryId: Long? = null): Result<List<ServiceItem>> {
        return try {
            val response: ApiResponse<List<ApiServiceDetail>> = client.get("/api/v1/services") {
                if (search.isNotBlank()) parameter("search", search)
                if (categoryId != null) parameter("category_id", categoryId)
                parameter("status", "VERIFIED") // Only VERIFIED services are discoverable
            }.body()

            if (response.success && response.data != null) {
                localStorage.saveCachedData("services_$search", json.encodeToString(response.data))
                val services = mapDtosToItems(response.data)
                Result.success(services)
            } else {
                Result.success(getCachedOrFallbackServices(search))
            }
        } catch (e: Exception) {
            Result.success(getCachedOrFallbackServices(search))
        }
    }

    suspend fun getServiceDetail(id: Long): Result<ApiServiceDetail?> {
        return try {
            val response: ApiResponse<ApiServiceDetail> = client.get("/api/v1/services/detail") {
                parameter("id", id)
            }.body()

            if (response.success && response.data != null) {
                localStorage.saveCachedData("service_detail_$id", json.encodeToString(response.data))
                Result.success(response.data)
            } else {
                Result.success(getCachedServiceDetail(id))
            }
        } catch (e: Exception) {
            Result.success(getCachedServiceDetail(id))
        }
    }

    private fun mapDtosToItems(dtos: List<ApiServiceDetail>): List<ServiceItem> {
        return dtos.map { dto ->
            ServiceItem(
                id = dto.id.toString(),
                titleBn = dto.title_bn,
                titleEn = dto.title_en,
                subtitleBn = dto.description_bn ?: "",
                subtitleEn = dto.description_en ?: "",
                category = dto.category_en ?: "General"
            )
        }
    }

    private fun getCachedOrFallbackCategories(): List<ApiServiceCategory> {
        val cached = localStorage.getCachedData("categories")
        if (cached != null) {
            try {
                return json.decodeFromString(cached)
            } catch (e: Exception) {}
        }
        return listOf(
            ApiServiceCategory(1, "जन्म নিবন্ধন", "Civil Status", "civil_status"),
            ApiServiceCategory(2, "জাতীয় পরিচয়পত্র", "Identity", "identity"),
            ApiServiceCategory(3, "পাসপোর্ট ও ইমিগ্রেশন", "Travel & Passport", "travel"),
            ApiServiceCategory(4, "ভূমি ও সম্পত্তি", "Land & Property", "property")
        )
    }

    private fun getCachedOrFallbackServices(search: String): List<ServiceItem> {
        val cached = localStorage.getCachedData("services_$search")
        if (cached != null) {
            try {
                val dtos: List<ApiServiceDetail> = json.decodeFromString(cached)
                return mapDtosToItems(dtos)
            } catch (e: Exception) {}
        }
        return SampleData.sampleServices
    }

    private fun getCachedServiceDetail(id: Long): ApiServiceDetail? {
        val cached = localStorage.getCachedData("service_detail_$id")
        if (cached != null) {
            try {
                return json.decodeFromString(cached)
            } catch (e: Exception) {}
        }
        return null
    }
}
