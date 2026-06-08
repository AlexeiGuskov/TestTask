package ru.ut.testtask.feature.cities.data.dto

import kotlinx.serialization.Serializable

@Serializable
data class CityDto(
    val id: Long,
    val name: String,
    val country: String,
    val pop: Long
)