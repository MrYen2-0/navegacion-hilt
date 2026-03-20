package com.alilopez.kt_demohilt.features.counter.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.alilopez.kt_demohilt.features.counter.domain.usecases.SumaUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CounterViewModel @Inject constructor(
    val sumaUseCase: SumaUseCase
) : ViewModel() {
    private val _count = MutableStateFlow(1U)
    val count = _count.asStateFlow()

    fun aumentar() {
        viewModelScope.launch {
            _count.value = sumaUseCase(count.value)
        }
    }
}