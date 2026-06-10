package ru.ut.testtask

import android.app.Application
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin
import ru.ut.testtask.core.di.KtorModule
import ru.ut.testtask.feature.cities.di.CitiesModule
import ru.ut.testtask.feature.citydetail.di.CityDetailModule

class App : Application() {

    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidContext(this@App)
            modules(
                KtorModule,
                CitiesModule,
                CityDetailModule,
            )
        }
    }
}