package ru.ut.testtask.feature.cities.impl.cities.presentation.converter

import org.junit.Assert.assertEquals
import org.junit.Test
import ru.ut.testtask.feature.cities.impl.cities.domain.model.City

class CityUiConverterTest {

    private val converter = CityUiConverter()

    @Test
    fun convert_mapsDomainCityToUiModel() {
        val city = City(
            id = 1L,
            name = "Самара",
            country = "Россия",
            population = 1_136_709L,
        )

        val actual = converter.convert(city)

        assertEquals(city.id, actual.id)
        assertEquals(city.name, actual.name)
        assertEquals(city.country, actual.country)
        assertEquals(city.population, actual.population)
    }
}
