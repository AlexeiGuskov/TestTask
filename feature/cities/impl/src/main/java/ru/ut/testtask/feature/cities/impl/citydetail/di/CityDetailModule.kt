package ru.ut.testtask.feature.cities.impl.citydetail.di

import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module
import ru.ut.testtask.feature.cities.impl.citydetail.presentation.CityDetailsViewModel

val CityDetailModule = module {

    viewModelOf(::CityDetailsViewModel)
}