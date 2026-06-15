package ru.ut.testtask.feature.cities.impl.cities.presentation.paging

import androidx.paging.PagingSource
import androidx.paging.PagingState
import io.mockk.coEvery
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import ru.ut.testtask.core.network.utils.NetworkException
import ru.ut.testtask.core.network.utils.NetworkManager
import ru.ut.testtask.feature.cities.impl.cities.domain.model.CitiesResult
import ru.ut.testtask.feature.cities.impl.cities.domain.model.City
import ru.ut.testtask.feature.cities.impl.cities.domain.repository.CitiesRepository
import ru.ut.testtask.feature.cities.impl.cities.presentation.converter.CityUiConverter
import ru.ut.testtask.feature.cities.impl.cities.presentation.model.CityUiModel

class CitiesPagingSourceTest {

    private val networkManager: NetworkManager = mockk()
    private val repository: CitiesRepository = mockk()
    private val cityUiConverter: CityUiConverter = mockk()

    private fun createPagingSource(query: String = "Moscow") = CitiesPagingSource(
        networkManager = networkManager,
        repository = repository,
        cityUiConverter = cityUiConverter,
        query = query,
    )

    private fun fakeCity(id: Long, name: String) = City(id = id, name = name, country = "Country", population = 1_000_000L)
    private fun fakeUiModel(id: Long, name: String) = CityUiModel(id = id, name = name, country = "Country", population = 1_000_000L)

    @Test
    fun load_firstPage_returnsConvertedItemsAndNextKey() = runTest {
        every { networkManager.isInternetAvailable() } returns true
        val cities = listOf(fakeCity(1L, "Moscow"), fakeCity(2L, "Saint Petersburg"))
        coEvery {
            repository.getCities(query = "Moscow", page = 1, limit = 20)
        } returns CitiesResult(items = cities, limit = 20, page = 1, total = 40)
        every { cityUiConverter.convert(any()) } answers { firstArg<City>().let { fakeUiModel(it.id, it.name) } }

        val pagingSource = createPagingSource()
        val params = PagingSource.LoadParams.Refresh<Int>(key = null, loadSize = 20, placeholdersEnabled = false)

        val result = pagingSource.load(params)

        assertTrue(result is PagingSource.LoadResult.Page)
        val page = result as PagingSource.LoadResult.Page
        assertEquals(2, page.data.size)
        assertEquals("Moscow", page.data[0].name)
        assertNull(page.prevKey)
        assertEquals(2, page.nextKey)
    }

    @Test
    fun load_lastPage_returnsPreviousKeyAndNoNextKey() = runTest {
        every { networkManager.isInternetAvailable() } returns true
        val cities = listOf(fakeCity(3L, "Kazan"))
        coEvery {
            repository.getCities(query = "Moscow", page = 2, limit = 20)
        } returns CitiesResult(items = cities, limit = 20, page = 2, total = 25)
        every { cityUiConverter.convert(any()) } answers { firstArg<City>().let { fakeUiModel(it.id, it.name) } }

        val pagingSource = createPagingSource()
        val params = PagingSource.LoadParams.Append<Int>(key = 2, loadSize = 20, placeholdersEnabled = false)

        val result = pagingSource.load(params)

        assertTrue(result is PagingSource.LoadResult.Page)
        val page = result as PagingSource.LoadResult.Page
        assertEquals(1, page.data.size)
        assertEquals(1, page.prevKey)
        assertNull(page.nextKey)
    }

    @Test
    fun load_whenNetworkIsUnavailable_returnsNetworkError() = runTest {
        every { networkManager.isInternetAvailable() } returns false

        val pagingSource = createPagingSource()
        val params = PagingSource.LoadParams.Refresh<Int>(key = null, loadSize = 20, placeholdersEnabled = false)

        val result = pagingSource.load(params)

        assertTrue(result is PagingSource.LoadResult.Error)
        val error = result as PagingSource.LoadResult.Error
        assertTrue(error.throwable is NetworkException)
    }
}
