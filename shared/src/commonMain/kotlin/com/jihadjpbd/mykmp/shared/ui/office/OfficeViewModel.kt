package com.jihadjpbd.mykmp.shared.ui.office

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jihadjpbd.mykmp.shared.data.models.ApiDivision
import com.jihadjpbd.mykmp.shared.data.models.ApiOffice
import com.jihadjpbd.mykmp.shared.preview.OfficeItem
import com.jihadjpbd.mykmp.shared.repository.OfficeRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class OfficeUiState {
    object Loading : OfficeUiState()
    data class Success(
        val offices: List<OfficeItem>,
        val divisions: List<ApiDivision>
    ) : OfficeUiState()
    data class Error(val message: String) : OfficeUiState()
}

class OfficeViewModel(
    private val officeRepository: OfficeRepository = OfficeRepository()
) : ViewModel() {

    private val _uiState = MutableStateFlow<OfficeUiState>(OfficeUiState.Loading)
    val uiState: StateFlow<OfficeUiState> = _uiState.asStateFlow()

    private val _selectedOffice = MutableStateFlow<ApiOffice?>(null)
    val selectedOffice: StateFlow<ApiOffice?> = _selectedOffice.asStateFlow()

    init {
        loadOffices()
    }

    fun loadOffices(divisionId: Long? = null, districtId: Long? = null, upazilaId: Long? = null) {
        viewModelScope.launch {
            _uiState.value = OfficeUiState.Loading

            val offResult = officeRepository.getOffices(divisionId, districtId, upazilaId)
            val divResult = officeRepository.getDivisions()

            _uiState.value = OfficeUiState.Success(
                offices = offResult.getOrDefault(emptyList()),
                divisions = divResult.getOrDefault(emptyList())
            )
        }
    }

    fun loadOfficeDetail(id: Long) {
        viewModelScope.launch {
            val result = officeRepository.getOfficeDetail(id)
            _selectedOffice.value = result.getOrNull()
        }
    }
}
