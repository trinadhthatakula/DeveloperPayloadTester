package com.spectra.developer.payload.tester.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.spectra.developer.payload.tester.domain.usecase.Base64UseCase
import com.spectra.developer.payload.tester.presentation.components.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class Base64ViewModel(private val base64UseCase: Base64UseCase) : ViewModel() {
    private val _uiState = MutableStateFlow<UiState<String>>(UiState.Idle)
    val uiState: StateFlow<UiState<String>> = _uiState

    fun encode(input: String) {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            val result = base64UseCase.encode(input)
            _uiState.value = UiState.Success(result)
        }
    }

    fun decode(input: String) {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            val result = base64UseCase.decode(input)
            _uiState.value = result.fold(
                onSuccess = { UiState.Success(it) },
                onFailure = { UiState.Error(it.message ?: "Decoding failed") }
            )
        }
    }

    fun clear() {
        _uiState.value = UiState.Idle
    }
}
