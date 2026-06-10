package ru.ut.testtask.feature.cities.impl.citydetail.presentation.model

sealed interface CityDetailsSideEffect {

    data class OpenBrowser(
        val url: String
    ) : CityDetailsSideEffect

    data object Back : CityDetailsSideEffect
}