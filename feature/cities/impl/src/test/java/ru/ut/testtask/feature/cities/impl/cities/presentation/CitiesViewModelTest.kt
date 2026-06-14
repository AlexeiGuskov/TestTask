package ru.ut.testtask.feature.cities.impl.cities.presentation

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.TestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TestWatcher
import org.junit.runner.Description
import ru.ut.testtask.core.network.utils.NetworkMonitor
import ru.ut.testtask.feature.cities.impl.cities.domain.model.CitiesResult
import ru.ut.testtask.feature.cities.impl.cities.domain.repository.CitiesRepository
import ru.ut.testtask.feature.cities.impl.cities.presentation.converter.CityUiConverter
import ru.ut.testtask.feature.cities.impl.cities.presentation.paging.CitiesPagerFactory

class CitiesViewModelTest {

    @get:Rule
    internal val mainDispatcherRule = MainDispatcherRule()

    private lateinit var viewModel: CitiesViewModel

    @Before
    fun setUp() {
        viewModel = CitiesViewModel(
            pagerFactory = CitiesPagerFactory(
                networkManager = TestNetworkMonitor,
                repository = TestCitiesRepository,
                cityUiConverter = CityUiConverter(),
            ),
        )
    }

    @Test
    fun onQueryChanged_updatesStateImmediatelyForBurstInput() {
        val input = "SamaraKazanMoscowSaintPetersburgNovosibirskYekaterinburg"

        input.indices.forEach { index ->
            val prefix = input.take(index + 1)

            viewModel.onQueryChanged(prefix)

            assertEquals(prefix, viewModel.container.stateFlow.value.query)
        }
    }
}

@OptIn(ExperimentalCoroutinesApi::class)
internal class MainDispatcherRule(
    private val dispatcher: TestDispatcher = StandardTestDispatcher(),
) : TestWatcher() {

    override fun starting(description: Description) {
        Dispatchers.setMain(dispatcher)
    }

    override fun finished(description: Description) {
        Dispatchers.resetMain()
    }
}

private object TestNetworkMonitor : NetworkMonitor {
    override fun isInternetAvailable(): Boolean = true
}

private object TestCitiesRepository : CitiesRepository {
    override suspend fun getCities(
        query: String,
        page: Int,
        limit: Int,
    ): CitiesResult = CitiesResult(
        items = emptyList(),
        limit = limit.toLong(),
        page = page.toLong(),
        total = 0,
    )
}
