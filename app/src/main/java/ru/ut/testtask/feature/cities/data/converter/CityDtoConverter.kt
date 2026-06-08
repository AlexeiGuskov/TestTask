package ru.ut.testtask.feature.cities.data.converter

import android.os.Build
import java.util.Locale
import ru.ut.testtask.feature.cities.data.dto.CityDto
import ru.ut.testtask.feature.cities.domain.model.City

internal class CityDtoConverter {

    fun convert(dto: CityDto): City =
        City(
            id = dto.id,
            name = dto.name,
            country = getLocale(dto.country),
            population = dto.pop,
        )

    private fun getLocale(country: String): Locale =
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.BAKLAVA) {
            Locale.of("", country)
        } else {
            Locale("", country)
        }
}