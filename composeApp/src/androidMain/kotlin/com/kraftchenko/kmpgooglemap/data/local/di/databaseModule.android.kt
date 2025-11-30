package com.kraftchenko.kmpgooglemap.data.local.di

import androidx.room.Room
import com.kraftchenko.kmpgooglemap.data.getDatabaseBuilder
import com.kraftchenko.kmpgooglemap.data.local.database.AppDataBase
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.Module
import org.koin.dsl.module

actual val databaseProviderModule = module {
    single {
        getDatabaseBuilder(androidContext()).build()
    }

    factory {
        get<AppDataBase>().provideCoordinateDao()
    }
}
