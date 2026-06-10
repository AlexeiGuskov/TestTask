package ru.ut.testtask.feature.citydetail.presentation.model

sealed interface CityDetailsSideEffect {

    data class OpenBrowser(
        val url: String
    ) : CityDetailsSideEffect

    data object Back : CityDetailsSideEffect
}