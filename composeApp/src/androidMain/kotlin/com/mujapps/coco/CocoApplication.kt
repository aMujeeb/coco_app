package com.mujapps.coco

import android.app.Application
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class CocoApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        initKoin()
    }

    private fun initKoin() {
        //val requiredModules =
            //sharedKoinModules + vieModelsModule + dataStoreModule(this@LocationTrackerApplication) + locationUtilModule(this@LocationTrackerApplication) + workersModule
        startKoin {
            androidContext(this@CocoApplication)
            //modules(requiredModules)
        }
    }
}