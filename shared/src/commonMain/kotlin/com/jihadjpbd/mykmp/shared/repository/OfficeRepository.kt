package com.jihadjpbd.mykmp.shared.repository

import com.jihadjpbd.mykmp.shared.data.models.ApiDivision
import com.jihadjpbd.mykmp.shared.data.models.ApiOffice
import com.jihadjpbd.mykmp.shared.data.models.ApiResponse
import com.jihadjpbd.mykmp.shared.data.storage.LocalDataStorage
import com.jihadjpbd.mykmp.shared.network.KtorClient
import com.jihadjpbd.mykmp.shared.preview.OfficeItem
import com.jihadjpbd.mykmp.shared.preview.SampleData
import io.ktor.client.call.*
import io.ktor.client.request.*
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

class OfficeRepository(
    private val localStorage: LocalDataStorage = LocalDataStorage()
) {
    private val client = KtorClient.client
    private val json = Json { ignoreUnknownKeys = true }

    suspend fun getOffices(divisionId: Long? = null, districtId: Long? = null, upazilaId: Long? = null): Result<List<OfficeItem>> {
        return try {
            val response: ApiResponse<List<ApiOffice>> = client.get("/api/v1/offices") {
                if (divisionId != null) parameter("division_id", divisionId)
                if (districtId != null) parameter("district_id", districtId)
                if (upazilaId != null) parameter("upazila_id", upazilaId)
            }.body()

            if (response.success && response.data != null) {
                localStorage.saveCachedData("offices", json.encodeToString(response.data))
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

    suspend fun getOfficeDetail(id: Long): Result<ApiOffice?> {
        return try {
            val response: ApiResponse<ApiOffice> = client.get("/api/v1/offices/detail") {
                parameter("id", id)
            }.body()
            if (response.success && response.data != null) {
                Result.success(response.data)
            } else {
                Result.success(null)
            }
        } catch (e: Exception) {
            Result.success(null)
        }
    }

    suspend fun getDivisions(): Result<List<ApiDivision>> {
        return try {
            val response: ApiResponse<List<ApiDivision>> = client.get("/api/v1/locations/divisions").body()
            if (response.success && response.data != null) {
                Result.success(response.data)
            } else {
                Result.success(emptyList())
            }
        } catch (e: Exception) {
            Result.success(emptyList())
        }
    }
}
