package ru.ut.testtask.feature.cities.impl.cities.domain.model

data class City(
    val id: Long,
    val name: String,
    val country: String,
    val population: Long,
)