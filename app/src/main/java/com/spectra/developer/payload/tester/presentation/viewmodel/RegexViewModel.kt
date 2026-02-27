package com.spectra.developer.payload.tester.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.spectra.developer.payload.tester.domain.usecase.RegexResult
import com.spectra.developer.payload.tester.domain.usecase.RegexTesterUseCase
import com.spectra.developer.payload.tester.presentation.components.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class RegexViewModel(private val regexTesterUseCase: RegexTesterUseCase) : ViewModel() {
    private val _uiState = MutableStateFlow<UiState<RegexResult>>(UiState.Idle)
    val uiState: StateFlow<UiState<RegexResult>> = _uiState

    fun testRegex(pattern: String, input: String) {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            val result = regexTesterUseCase(pattern, input)
            if (result.error != null) {
                _uiState.value = UiState.Error(result.error)
            } else {
                _uiState.value = UiState.Success(result)
            }
        }
    }

    fun clear() {
        _uiState.value = UiState.Idle
    }
}
