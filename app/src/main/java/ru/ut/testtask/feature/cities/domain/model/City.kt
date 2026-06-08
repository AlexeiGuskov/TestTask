package ru.ut.testtask.feature.cities.domain.model

import java.util.Locale

data class City(
    val id: Long,
    val name: String,
    val country: Locale,
    val population: Long,
)