package ru.ut.testtask.feature.cities.impl.cities.presentation.converter

import org.junit.Assert.assertEquals
import org.junit.Test
import ru.ut.testtask.feature.cities.impl.cities.domain.model.City

class CityUiConverterTest {

    private val converter = CityUiConverter()

    @Test
    fun convert_mapsDomainCityToUiModel() {
        val city = City(
            id = 42L,
            name = "Moscow",
            country = "Russia",
            population = 12_000_000L,
        )

        val result = converter.convert(city)

        assertEquals(42L, result.id)
        assertEquals("Moscow", result.name)
        assertEquals("Russia", result.country)
        assertEquals(12_000_000L, result.population)
    }
}
