package ru.ut.testtask.feature.cities.impl.cities.di

import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module
import ru.ut.testtask.feature.cities.impl.cities.data.converter.CitiesResultDtoConverter
import ru.ut.testtask.feature.cities.impl.cities.data.converter.CityDtoConverter
import ru.ut.testtask.feature.cities.impl.cities.data.datasource.CitiesApi
import ru.ut.testtask.feature.cities.impl.cities.data.datasource.CitiesApiImpl
import ru.ut.testtask.feature.cities.impl.cities.data.datasource.GeocoderSource
import ru.ut.testtask.feature.cities.impl.cities.data.datasource.GeocoderSourceImpl
import ru.ut.testtask.feature.cities.impl.cities.data.repository.CitiesRepositoryImpl
import ru.ut.testtask.feature.cities.impl.cities.domain.repository.CitiesRepository
import ru.ut.testtask.feature.cities.impl.cities.presentation.CitiesViewModel
import ru.ut.testtask.feature.cities.impl.cities.presentation.converter.CityUiConverter
import ru.ut.testtask.feature.cities.impl.cities.presentation.paging.CitiesPagerFactory

val CitiesModule = module {

    viewModelOf(::CitiesViewModel)

    factory {
        CitiesPagerFactory(
            networkManager = get(),
            repository = get(),
            cityUiConverter = get(),
        )
    }

    single {
        CityUiConverter()
    }

    single<CitiesRepository> {
        CitiesRepositoryImpl(
            api = get(),
            geocoder = get(),
            cityResultConverter = get(),
            cityConverter = get(),
        )
    }

    single<GeocoderSource> {
        GeocoderSourceImpl(
            context = get(),
        )
    }

    single {
        CitiesResultDtoConverter()
    }

    single {
        CityDtoConverter()
    }

    single<CitiesApi> {
        CitiesApiImpl(
            client = get(),
        )
    }
}