package com.alilopez.kt_demohilt.features.counter.domain.usecases

class SumaUseCase {
    suspend operator fun invoke(numeroActual: UInt): UInt {
        return numeroActual + 1U
    }
}