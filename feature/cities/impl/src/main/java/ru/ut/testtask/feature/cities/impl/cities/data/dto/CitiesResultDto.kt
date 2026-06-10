package ru.ut.testtask.feature.cities.impl.cities.data.dto

import kotlinx.serialization.Serializable

@Serializable
data class CitiesResultDto(
    val items: List<CityDto>,
    val limit: Long,
    val page: Long,
    val total: Long,
)
