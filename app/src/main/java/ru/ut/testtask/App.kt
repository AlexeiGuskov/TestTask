package ru.ut.testtask

import android.app.Application
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin
import ru.ut.testtask.core.network.NetworkModule
import ru.ut.testtask.feature.cities.impl.di.СitiesFeatureModule

class App : Application() {

    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidContext(this@App)
            modules(
                NetworkModule,
                СitiesFeatureModule,
            )
        }
    }
}