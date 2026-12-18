package com.jihadjpbd.mykmp.shared.ui.services

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jihadjpbd.mykmp.shared.data.models.ApiServiceCategory
import com.jihadjpbd.mykmp.shared.data.models.ApiServiceDetail
import com.jihadjpbd.mykmp.shared.data.storage.LocalDataStorage
import com.jihadjpbd.mykmp.shared.preview.ServiceItem
import com.jihadjpbd.mykmp.shared.repository.ServiceRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class ServiceUiState {
    object Loading : ServiceUiState()
    data class Success(
        val categories: List<ApiServiceCategory>,
        val services: List<ServiceItem>,
        val isOffline: Boolean = false
    ) : ServiceUiState()
    data class Error(val message: String) : ServiceUiState()
}

class ServiceViewModel(
    private val serviceRepository: ServiceRepository = ServiceRepository(),
    private val localStorage: LocalDataStorage = LocalDataStorage()
) : ViewModel() {

    private val _uiState = MutableStateFlow<ServiceUiState>(ServiceUiState.Loading)
    val uiState: StateFlow<ServiceUiState> = _uiState.asStateFlow()

    private val _selectedDetail = MutableStateFlow<ApiServiceDetail?>(null)
    val selectedDetail: StateFlow<ApiServiceDetail?> = _selectedDetail.asStateFlow()

    private val _checkedDocs = MutableStateFlow<Set<String>>(emptySet())
    val checkedDocs: StateFlow<Set<String>> = _checkedDocs.asStateFlow()

    init {
        loadHomeData()
    }

    fun loadHomeData(search: String = "", categoryId: Long? = null) {
        viewModelScope.launch {
            _uiState.value = ServiceUiState.Loading

            val catResult = serviceRepository.getCategories()
            val srvResult = serviceRepository.getServices(search, categoryId)

            val categories = catResult.getOrDefault(emptyList())
            val services = srvResult.getOrDefault(emptyList())

            _uiState.value = ServiceUiState.Success(
                categories = categories,
                services = services
            )
        }
    }

    fun loadServiceDetail(id: Long) {
        viewModelScope.launch {
            val result = serviceRepository.getServiceDetail(id)
            val detail = result.getOrNull()
            _selectedDetail.value = detail
            if (detail != null) {
                _checkedDocs.value = localStorage.getCheckedDocumentIds(id.toString())
            }
        }
    }

    fun toggleChecklistDocument(serviceId: String, documentId: String) {
        val updated = localStorage.toggleDocumentCheck(serviceId, documentId)
        _checkedDocs.value = updated
    }
}
