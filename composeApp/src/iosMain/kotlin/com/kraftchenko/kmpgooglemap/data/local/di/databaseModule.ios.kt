package com.kraftchenko.kmpgooglemap.data.local.di

import com.kraftchenko.kmpgooglemap.data.getDatabaseBuilder
import org.koin.core.module.Module
import org.koin.dsl.module

actual val databaseProviderModule = module {
    single {
        getDatabaseBuilder().build()
    }
}