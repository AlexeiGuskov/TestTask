package ru.ut.testtask.feature.cities.impl.cities.presentation.paging

import androidx.paging.PagingSource
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import ru.ut.testtask.core.network.utils.NetworkException
import ru.ut.testtask.core.network.utils.NetworkMonitor
import ru.ut.testtask.feature.cities.impl.cities.domain.model.CitiesResult
import ru.ut.testtask.feature.cities.impl.cities.domain.model.City
import ru.ut.testtask.feature.cities.impl.cities.domain.repository.CitiesRepository
import ru.ut.testtask.feature.cities.impl.cities.presentation.converter.CityUiConverter
import ru.ut.testtask.feature.cities.impl.cities.presentation.model.CityUiModel

class CitiesPagingSourceTest {

    @Test
    fun load_whenNetworkIsUnavailable_returnsNetworkError() = runTest {
        val source = createSource(
            networkAvailable = false,
            repository = FakeCitiesRepository(),
        )

        val result = source.load(refreshParams())

        assertTrue(result is PagingSource.LoadResult.Error)
        assertTrue((result as PagingSource.LoadResult.Error).throwable is NetworkException)
    }

    @Test
    fun load_firstPage_returnsConvertedItemsAndNextKey() = runTest {
        val repository = FakeCitiesRepository(
            result = CitiesResult(
                items = listOf(
                    City(1L, "Самара", "Россия", 1_136_709L),
                    City(2L, "Казань", "Россия", 1_308_660L),
                ),
                limit = 2,
                page = 1,
                total = 5,
            )
        )
        val source = createSource(repository = repository, query = "са")

        val result = source.load(refreshParams(loadSize = 2))

        assertEquals(
            PagingSource.LoadResult.Page(
                data = listOf(
                    CityUiModel(1L, "Самара", "Россия", 1_136_709L),
                    CityUiModel(2L, "Казань", "Россия", 1_308_660L),
                ),
                prevKey = null,
                nextKey = 2,
            ),
            result
        )
        assertEquals("са", repository.lastQuery)
        assertEquals(1, repository.lastPage)
        assertEquals(2, repository.lastLimit)
    }

    @Test
    fun load_lastPage_returnsPreviousKeyAndNoNextKey() = runTest {
        val source = createSource(
            repository = FakeCitiesRepository(
                result = CitiesResult(
                    items = listOf(City(5L, "Уфа", "Россия", 1_144_809L)),
                    limit = 2,
                    page = 3,
                    total = 5,
                )
            )
        )

        val result = source.load(refreshParams(key = 3, loadSize = 2))

        assertEquals(
            PagingSource.LoadResult.Page(
                data = listOf(CityUiModel(5L, "Уфа", "Россия", 1_144_809L)),
                prevKey = 2,
                nextKey = null,
            ),
            result
        )
    }

    private fun createSource(
        networkAvailable: Boolean = true,
        repository: FakeCitiesRepository,
        query: String = "",
    ) = CitiesPagingSource(
        networkManager = FakeNetworkMonitor(networkAvailable),
        repository = repository,
        cityUiConverter = CityUiConverter(),
        query = query,
    )

    private fun refreshParams(
        key: Int? = null,
        loadSize: Int = 20,
    ) = PagingSource.LoadParams.Refresh(
        key = key,
        loadSize = loadSize,
        placeholdersEnabled = false,
    )
}

private class FakeNetworkMonitor(
    private val available: Boolean,
) : NetworkMonitor {
    override fun isInternetAvailable(): Boolean = available
}

private class FakeCitiesRepository(
    private val result: CitiesResult = CitiesResult(
        items = emptyList(),
        limit = 20,
        page = 1,
        total = 0,
    ),
) : CitiesRepository {

    var lastQuery: String? = null
        private set
    var lastPage: Int? = null
        private set
    var lastLimit: Int? = null
        private set

    override suspend fun getCities(
        query: String,
        page: Int,
        limit: Int,
    ): CitiesResult {
        lastQuery = query
        lastPage = page
        lastLimit = limit
        return result
    }
}
