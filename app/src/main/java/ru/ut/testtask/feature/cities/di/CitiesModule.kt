package ru.ut.testtask.feature.cities.di

import org.koin.dsl.module
import ru.ut.testtask.feature.cities.data.converter.CityDtoConverter
import ru.ut.testtask.feature.cities.data.datasource.CitiesApi
import ru.ut.testtask.feature.cities.data.datasource.CitiesApiImpl
import ru.ut.testtask.feature.cities.data.repository.CitiesRepositoryImpl
import ru.ut.testtask.feature.cities.domain.repository.CitiesRepository
import ru.ut.testtask.feature.cities.domain.usecase.GetCitiesUseCase

val CitiesModule = module {

    factory {
        GetCitiesUseCase(get())
    }

    single<CitiesRepository> {
        CitiesRepositoryImpl(
            api = get(),
            cityConverter = get(),
        )
    }

    single {
        CityDtoConverter()
    }

    single<CitiesApi> {
        CitiesApiImpl(get())
    }
}