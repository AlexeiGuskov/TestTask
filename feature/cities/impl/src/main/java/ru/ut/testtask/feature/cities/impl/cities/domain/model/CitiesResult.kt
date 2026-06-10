package ru.ut.testtask.feature.cities.impl.cities.domain.model

data class CitiesResult(
    val items: List<City>,
    val limit: Long,
    val page: Long,
    val total: Long,
)
