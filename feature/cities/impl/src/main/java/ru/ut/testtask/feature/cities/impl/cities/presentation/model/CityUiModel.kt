package ru.ut.testtask.feature.cities.impl.cities.presentation.model

import kotlinx.serialization.Serializable

@Serializable
data class CityUiModel(
    val id: Long,
    val name: String,
    val country: String,
    val population: Long,
)
