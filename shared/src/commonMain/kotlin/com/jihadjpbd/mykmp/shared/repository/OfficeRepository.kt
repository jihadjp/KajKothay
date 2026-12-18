package com.jihadjpbd.mykmp.shared.repository

import com.jihadjpbd.mykmp.shared.data.models.ApiOffice
import com.jihadjpbd.mykmp.shared.data.models.ApiResponse
import com.jihadjpbd.mykmp.shared.network.KtorClient
import com.jihadjpbd.mykmp.shared.preview.OfficeItem
import com.jihadjpbd.mykmp.shared.preview.SampleData
import io.ktor.client.call.*
import io.ktor.client.request.*

class OfficeRepository {
    private val client = KtorClient.client

    suspend fun getOffices(): Result<List<OfficeItem>> {
        return try {
            val response: ApiResponse<List<ApiOffice>> = client.get("/api/v1/offices").body()
            if (response.success && response.data != null) {
                val offices = response.data.map { dto ->
                    OfficeItem(
                        id = dto.id.toString(),
                        nameBn = dto.name_bn,
                        nameEn = dto.name_en,
                        phone = dto.phone ?: "",
                        addressBn = dto.address_bn ?: "",
                        addressEn = dto.address_en ?: ""
                    )
                }
                Result.success(offices)
            } else {
                Result.success(SampleData.sampleOffices)
            }
        } catch (e: Exception) {
            Result.success(SampleData.sampleOffices)
        }
    }
}
