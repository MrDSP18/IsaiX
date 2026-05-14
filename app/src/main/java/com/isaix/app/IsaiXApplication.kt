package com.isaix.app

import android.app.Application
import com.isaix.app.di.featureModule
import com.isaix.core.audio.AndroidIsaiXPlayer
import com.isaix.core.audio.IsaiXPlayer
import com.isaix.core.network.InnertubeExtractor
import com.isaix.core.network.createHttpClient
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin
import org.koin.dsl.module

class IsaiXApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        
        startKoin {
            androidContext(this@IsaiXApplication)
            modules(appModule, featureModule)
        }
    }
}

val appModule = module {
    single { createHttpClient() }
    single { InnertubeExtractor(get()) }
    single<IsaiXPlayer> { AndroidIsaiXPlayer(get()) }
}
