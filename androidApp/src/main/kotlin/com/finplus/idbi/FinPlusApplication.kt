package com.finplus.idbi

import android.app.Application
import com.finplus.idbi.core.di.sharedModule
import com.finplus.idbi.di.appModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class FinPlusApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@FinPlusApplication)
            modules(sharedModule, appModule)
        }
    }
}
