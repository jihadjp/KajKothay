package com.jihadjpbd.mykmp.shared.repository

import com.jihadjpbd.mykmp.shared.data.models.ApiResponse
import com.jihadjpbd.mykmp.shared.data.models.ApiServiceCategory
import com.jihadjpbd.mykmp.shared.data.models.ApiServiceDetail
import com.jihadjpbd.mykmp.shared.network.KtorClient
import com.jihadjpbd.mykmp.shared.preview.SampleData
import com.jihadjpbd.mykmp.shared.preview.ServiceItem
import io.ktor.client.call.*
import io.ktor.client.request.*

class ServiceRepository {
    private val client = KtorClient.client

    suspend fun getCategories(): Result<List<ApiServiceCategory>> {
        return try {
            val response: ApiResponse<List<ApiServiceCategory>> = client.get("/api/v1/categories").body()
            if (response.success && response.data != null) {
                Result.success(response.data)
            } else {
                Result.success(getFallbackCategories())
            }
        } catch (e: Exception) {
            Result.success(getFallbackCategories())
        }
    }

    suspend fun getServices(search: String = ""): Result<List<ServiceItem>> {
        return try {
            val response: ApiResponse<List<ApiServiceDetail>> = client.get("/api/v1/services") {
                if (search.isNotBlank()) parameter("search", search)
            }.body()

            if (response.success && response.data != null) {
                val services = response.data.map { dto ->
                    ServiceItem(
                        id = dto.id.toString(),
                        titleBn = dto.title_bn,
                        titleEn = dto.title_en,
                        subtitleBn = dto.description_bn ?: "",
                        subtitleEn = dto.description_en ?: "",
                        category = dto.category_en ?: "General"
                    )
                }
                Result.success(services)
            } else {
                Result.success(SampleData.sampleServices)
            }
        } catch (e: Exception) {
            Result.success(SampleData.sampleServices)
        }
    }

    private fun getFallbackCategories(): List<ApiServiceCategory> {
        return listOf(
            ApiServiceCategory(1, "জন্ম নিবন্ধন", "Civil Status", "civil_status"),
            ApiServiceCategory(2, "জাতীয় পরিচয়পত্র", "Identity", "identity"),
            ApiServiceCategory(3, "পাসপোর্ট ও ইমিগ্রেশন", "Travel & Passport", "travel"),
            ApiServiceCategory(4, "ভূমি ও সম্পত্তি", "Land & Property", "property")
        )
    }
}
