package com.kraftchenko.kmpgooglemap.data.local.di

import androidx.room.Room
import org.koin.dsl.module
import com.kraftchenko.kmpgooglemap.data.local.database.AppDataBase
import org.koin.core.module.Module

val databaseModule = module {
    factory { get<AppDataBase>().provideCoordinateDao() }
}

expect val databaseProviderModule: Module
