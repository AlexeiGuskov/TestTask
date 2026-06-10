package ru.ut.testtask.feature.cities.impl.di

import org.koin.dsl.module
import ru.ut.testtask.feature.cities.api.CitiesFeatureApi
import ru.ut.testtask.feature.cities.impl.cities.di.CitiesModule
import ru.ut.testtask.feature.cities.impl.citydetail.di.CityDetailModule
import ru.ut.testtask.feature.cities.impl.navigation.CitiesFeatureApiImpl

val СitiesFeatureModule = module {

    includes(
        CitiesModule,
        CityDetailModule,
    )

    single<CitiesFeatureApi> {
        CitiesFeatureApiImpl()
    }
}