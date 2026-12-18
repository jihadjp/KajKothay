package com.jihadjpbd.mykmp.shared.data.models

import kotlinx.serialization.Serializable

@Serializable
data class ApiServiceCategory(
    val id: Long,
    val name_bn: String,
    val name_en: String,
    val code: String,
    val icon: String? = null
)

@Serializable
data class ApiServiceRequirement(
    val id: Long,
    val title_bn: String,
    val title_en: String,
    val is_mandatory: Boolean = true,
    val order_num: Int = 0
)

@Serializable
data class ApiServiceStep(
    val id: Long,
    val step_number: Int,
    val title_bn: String,
    val title_en: String,
    val description_bn: String? = null,
    val description_en: String? = null
)

@Serializable
data class ApiServiceDetail(
    val id: Long,
    val category_id: Long? = null,
    val code: String,
    val title_bn: String,
    val title_en: String,
    val description_bn: String? = null,
    val description_en: String? = null,
    val category_bn: String? = null,
    val category_en: String? = null,
    val requirements: List<ApiServiceRequirement> = emptyList(),
    val steps: List<ApiServiceStep> = emptyList()
)

@Serializable
data class ApiOffice(
    val id: Long,
    val name_bn: String,
    val name_en: String,
    val phone: String? = null,
    val email: String? = null,
    val address_bn: String? = null,
    val address_en: String? = null,
    val division_bn: String? = null,
    val district_bn: String? = null
)

@Serializable
data class ApiDivision(
    val id: Long,
    val name_bn: String,
    val name_en: String,
    val code: String? = null
)
