package com.kraftchenko.kmpgooglemap.di

import com.kraftchenko.kmpgooglemap.data.local.di.databaseModule
import com.kraftchenko.kmpgooglemap.data.local.di.databaseProviderModule
import com.kraftchenko.kmpgooglemap.data.repository.CoordinateRepositoryImpl
import com.kraftchenko.kmpgooglemap.domain.CoordinateRepository
import com.kraftchenko.kmpgooglemap.domain.usecase.AddCoordinateUseCase
import com.kraftchenko.kmpgooglemap.domain.usecase.ObserveCoordinatesUseCase
import com.kraftchenko.kmpgooglemap.presentor.coordinate.CoordinateViewModel
import com.kraftchenko.kmpgooglemap.presentor.map.MapViewModel
import kotlinx.coroutines.NonCancellable.get
import org.koin.core.context.startKoin
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module
import org.koin.dsl.KoinAppDeclaration
import org.koin.dsl.bind
import kotlin.coroutines.EmptyCoroutineContext.get

val dataModule = module {

    //repositories
    single<CoordinateRepository> { CoordinateRepositoryImpl(get()) }

    //use cases
    factory { AddCoordinateUseCase(get()) }
    factory { ObserveCoordinatesUseCase(get()) }

    //viewmodel
    factory { CoordinateViewModel(get(), get()) }
    factory { MapViewModel(get()) }

}



//DON'T REMOVE. REQUIRED FOR IOS
fun initKoin() = initKoin { }


fun initKoin(appDeclaration: KoinAppDeclaration = {}) = startKoin {
    appDeclaration()
    modules(dataModule, databaseModule, databaseProviderModule)
}
