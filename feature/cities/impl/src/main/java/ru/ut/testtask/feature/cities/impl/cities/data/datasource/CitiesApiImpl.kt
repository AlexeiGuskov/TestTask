package ru.ut.testtask.feature.cities.impl.cities.data.datasource

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import ru.ut.testtask.feature.cities.impl.cities.data.dto.CitiesResultDto

internal class CitiesApiImpl(
    private val client: HttpClient,
) : CitiesApi {

    override suspend fun getCities(
        query: String,
        page: Int,
        limit: Int
    ): CitiesResultDto =
        client
            .get("cities") {
                parameter("query", query)
                parameter("page", page)
                parameter("limit", limit)
            }
            .body()
}