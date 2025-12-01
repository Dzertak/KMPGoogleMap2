package com.kraftchenko.kmpgooglemap.data.local.di

import com.kraftchenko.kmpgooglemap.data.getDatabaseBuilder
import com.kraftchenko.kmpgooglemap.data.repository.CoordinateRepositoryImpl
import com.kraftchenko.kmpgooglemap.domain.CoordinateRepository
import com.kraftchenko.kmpgooglemap.domain.usecase.AddCoordinateUseCase
import com.kraftchenko.kmpgooglemap.domain.usecase.ObserveCoordinatesUseCase
import com.kraftchenko.kmpgooglemap.presentor.coordinate.CoordinateViewModel
import com.kraftchenko.kmpgooglemap.presentor.map.MapViewModel
import org.koin.core.module.Module
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

actual val databaseProviderModule = module {
    single {
        getDatabaseBuilder().build()
    }

    //repositories
    single<CoordinateRepository> { CoordinateRepositoryImpl(get()) }

    //use cases
    factory { AddCoordinateUseCase(get()) }
    factory { ObserveCoordinatesUseCase(get()) }

    //viewmodel
    viewModel { CoordinateViewModel(get(), get()) }
    viewModel { MapViewModel(get()) }
}