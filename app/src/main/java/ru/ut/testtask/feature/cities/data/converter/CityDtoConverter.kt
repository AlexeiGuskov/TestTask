package ru.ut.testtask.feature.cities.data.converter

import ru.ut.testtask.feature.cities.data.dto.CityDto
import ru.ut.testtask.feature.cities.domain.model.City

internal class CityDtoConverter {

    fun convert(dto: CityDto, cityName: String, countryName: String): City =
        City(
            id = dto.id,
            name = cityName,
            country = countryName,
            population = dto.pop,
        )
}