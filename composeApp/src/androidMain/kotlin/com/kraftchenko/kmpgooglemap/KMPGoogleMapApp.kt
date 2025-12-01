package com.kraftchenko.kmpgooglemap

import android.app.Application
import com.kraftchenko.kmpgooglemap.data.local.di.databaseModule
import com.kraftchenko.kmpgooglemap.data.local.di.databaseProviderModule
import com.kraftchenko.kmpgooglemap.di.dataModule
import com.kraftchenko.kmpgooglemap.di.initKoin
import org.koin.android.ext.koin.androidContext

class KMPGoogleMapApp() : Application() {
    override fun onCreate() {
        super.onCreate()
        initKoin{
            androidContext(this@KMPGoogleMapApp)
            modules(dataModule, databaseModule, databaseProviderModule)
        }
    }
}