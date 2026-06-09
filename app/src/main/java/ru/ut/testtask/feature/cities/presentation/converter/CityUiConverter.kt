package ru.ut.testtask.feature.cities.presentation.converter

import java.util.Locale
import ru.ut.testtask.feature.cities.domain.model.City
import ru.ut.testtask.feature.cities.presentation.model.CityUiModel

internal class CityUiConverter {

    private companion object {
        val ruLocale = Locale("ru")
    }

    fun convert(city: City): CityUiModel = CityUiModel(
        id = city.id,
        name = city.name,
        population = city.population,
        country = city.country.getDisplayCountry(ruLocale),
    )
}