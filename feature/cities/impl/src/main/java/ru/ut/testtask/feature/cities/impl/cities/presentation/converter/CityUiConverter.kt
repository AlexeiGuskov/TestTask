package ru.ut.testtask.feature.cities.impl.cities.presentation.converter

import ru.ut.testtask.feature.cities.impl.cities.domain.model.City
import ru.ut.testtask.feature.cities.impl.cities.presentation.model.CityUiModel

internal class CityUiConverter {

    fun convert(city: City): CityUiModel = CityUiModel(
        id = city.id,
        name = city.name,
        population = city.population,
        country = city.country,
    )
}