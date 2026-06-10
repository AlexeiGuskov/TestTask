package ru.ut.testtask.feature.cities.impl.cities.data.dto

import kotlinx.serialization.Serializable

@Serializable
data class CityDto(
    val id: Long,
    val name: String,
    val country: String,
    val lat: Double,
    val lon: Double,
    val pop: Long
)