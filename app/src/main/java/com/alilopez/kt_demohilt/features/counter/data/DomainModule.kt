package com.alilopez.kt_demohilt.features.counter.data

import com.alilopez.kt_demohilt.features.counter.domain.usecases.SumaUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
object DomainModule {
    @Provides
    fun provideSumaUseCase(): SumaUseCase {
        return SumaUseCase()
    }
}