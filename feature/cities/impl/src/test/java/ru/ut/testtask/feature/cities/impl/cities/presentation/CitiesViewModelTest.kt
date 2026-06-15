package ru.ut.testtask.feature.cities.impl.cities.presentation

import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import ru.ut.testtask.feature.cities.impl.cities.presentation.model.CitiesUiState
import ru.ut.testtask.feature.cities.impl.cities.presentation.paging.CitiesPagerFactory

@OptIn(ExperimentalCoroutinesApi::class)
class CitiesViewModelTest {

    private val testDispatcher = StandardTestDispatcher()
    private val pagerFactory: CitiesPagerFactory = mockk(relaxed = true)

    private lateinit var viewModel: CitiesViewModel

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        viewModel = CitiesViewModel(pagerFactory = pagerFactory)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun initialState_hasEmptyQuery() {
        val state = viewModel.container.stateFlow.value
        assertEquals(CitiesUiState(), state)
        assertEquals("", state.query)
    }

    @Test
    fun initialState_defaultContainerIsCreated() {
        val container = viewModel.container
        assertEquals(CitiesUiState(), container.stateFlow.value)
    }
}
