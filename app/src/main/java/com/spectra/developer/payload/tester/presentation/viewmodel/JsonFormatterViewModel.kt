package com.spectra.developer.payload.tester.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.spectra.developer.payload.tester.domain.usecase.FormatJsonUseCase
import com.spectra.developer.payload.tester.presentation.components.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class JsonFormatterViewModel(private val formatJsonUseCase: FormatJsonUseCase) : ViewModel() {
    private val _uiState = MutableStateFlow<UiState<String>>(UiState.Idle)
    val uiState: StateFlow<UiState<String>> = _uiState

    fun formatJson(input: String) {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            val result = formatJsonUseCase(input)
            _uiState.value = result.fold(
                onSuccess = { UiState.Success(it) },
                onFailure = { UiState.Error(it.message ?: "Unknown error") }
            )
        }
    }

    fun clear() {
        _uiState.value = UiState.Idle
    }
}
