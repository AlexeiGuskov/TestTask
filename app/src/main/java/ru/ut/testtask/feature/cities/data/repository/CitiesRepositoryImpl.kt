package ru.ut.testtask.feature.cities.data.repository

import ru.ut.testtask.feature.cities.data.converter.CityDtoConverter
import ru.ut.testtask.feature.cities.data.datasource.CitiesApi
import ru.ut.testtask.feature.cities.domain.model.City
import ru.ut.testtask.feature.cities.domain.repository.CitiesRepository

internal class CitiesRepositoryImpl(
    private val api: CitiesApi,
    private val cityConverter: CityDtoConverter,
) : CitiesRepository {

    override suspend fun getCities(
        query: String,
        page: Int,
        limit: Int
    ): List<City> = api
        .getCities(
            query = query,
            page = page,
            limit = limit,
        )
        .map(cityConverter::convert)
}