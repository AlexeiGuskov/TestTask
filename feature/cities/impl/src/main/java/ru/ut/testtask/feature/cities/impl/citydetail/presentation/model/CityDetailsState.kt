package ru.ut.testtask.feature.cities.impl.citydetail.presentation.model

import androidx.compose.runtime.Immutable

@Immutable
data class CityDetailsState(
    val id: Long,
    val name: String,
    val country: String,
    val population: String,
)