package com.spectra.developer.payload.tester.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.spectra.developer.payload.tester.domain.usecase.DecodeJwtUseCase
import com.spectra.developer.payload.tester.domain.usecase.JwtDecoded
import com.spectra.developer.payload.tester.presentation.components.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class JwtDecoderViewModel(private val decodeJwtUseCase: DecodeJwtUseCase) : ViewModel() {
    private val _uiState = MutableStateFlow<UiState<JwtDecoded>>(UiState.Idle)
    val uiState: StateFlow<UiState<JwtDecoded>> = _uiState

    fun decodeJwt(token: String) {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            val result = decodeJwtUseCase(token)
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
