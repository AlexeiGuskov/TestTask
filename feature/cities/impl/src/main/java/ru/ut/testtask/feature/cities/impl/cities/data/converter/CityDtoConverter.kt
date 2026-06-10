package ru.ut.testtask.feature.cities.impl.cities.data.converter

import ru.ut.testtask.feature.cities.impl.cities.domain.model.City
import ru.ut.testtask.feature.cities.impl.cities.data.dto.CityDto

internal class CityDtoConverter {

    fun convert(dto: CityDto, cityName: String, countryName: String): City =
        City(
            id = dto.id,
            name = cityName,
            country = countryName,
            population = dto.pop,
        )
}