package ru.ut.testtask.feature.cities.di

import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module
import ru.ut.testtask.feature.cities.data.converter.CitiesResultDtoConverter
import ru.ut.testtask.feature.cities.data.converter.CityDtoConverter
import ru.ut.testtask.feature.cities.data.datasource.CitiesApi
import ru.ut.testtask.feature.cities.data.datasource.CitiesApiImpl
import ru.ut.testtask.feature.cities.data.datasource.GeocoderSource
import ru.ut.testtask.feature.cities.data.datasource.GeocoderSourceImpl
import ru.ut.testtask.feature.cities.data.repository.CitiesRepositoryImpl
import ru.ut.testtask.feature.cities.domain.repository.CitiesRepository
import ru.ut.testtask.feature.cities.presentation.CitiesViewModel
import ru.ut.testtask.feature.cities.presentation.converter.CityUiConverter
import ru.ut.testtask.feature.cities.presentation.paging.CitiesPagerFactory

val CitiesModule = module {

    viewModel {
        CitiesViewModel(
            pagerFactory = get(),
        )
    }

    factory {
        CitiesPagerFactory(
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