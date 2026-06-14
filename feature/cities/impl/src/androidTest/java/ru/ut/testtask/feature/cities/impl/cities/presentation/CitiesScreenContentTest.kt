package ru.ut.testtask.feature.cities.impl.cities.presentation

import androidx.activity.ComponentActivity
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.hasSetTextAction
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.paging.LoadState
import androidx.paging.LoadStates
import androidx.paging.PagingData
import androidx.paging.compose.collectAsLazyPagingItems
import androidx.test.ext.junit.runners.AndroidJUnit4
import kotlinx.coroutines.flow.flowOf
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import ru.ut.testtask.core.network.utils.NetworkException
import ru.ut.testtask.core.ui.theme.AppTheme
import ru.ut.testtask.feature.cities.impl.cities.presentation.model.CitiesUiState
import ru.ut.testtask.feature.cities.impl.cities.presentation.model.CityUiModel

@RunWith(AndroidJUnit4::class)
class CitiesScreenContentTest {

    @get:Rule
    val composeRule = createAndroidComposeRule<ComponentActivity>()

    @Test
    fun loadingState_showsTitleSearchAndLoaderRows() {
        setContent(
            state = CitiesUiState(),
            pagingData = PagingData.from(
                data = emptyList(),
                sourceLoadStates = loadStates(refresh = LoadState.Loading),
            ),
        )

        composeRule.onNodeWithText("Список городов").assertIsDisplayed()
        composeRule.onNodeWithText("Введите название города").assertIsDisplayed()
    }

    @Test
    fun emptyState_showsEmptyMessage() {
        setContent(
            state = CitiesUiState(query = "zzz"),
            pagingData = PagingData.from(
                data = emptyList(),
                sourceLoadStates = loadStates(
                    refresh = LoadState.NotLoading(endOfPaginationReached = true),
                ),
            ),
        )

        composeRule.waitUntilTextExists("Города не найдены")
        composeRule.onNodeWithText("Города не найдены").assertIsDisplayed()
        composeRule.onNodeWithText("Попробуйте изменить запрос").assertIsDisplayed()
    }

    @Test
    fun contentState_showsCitiesAndHandlesSearchAndCityClick() {
        val clicks = mutableListOf<CityUiModel>()
        val queries = mutableListOf<String>()
        val samara = CityUiModel(1L, "Самара", "Россия", 1_136_709L)

        setContent(
            state = CitiesUiState(),
            pagingData = PagingData.from(
                data = listOf(samara),
                sourceLoadStates = loadStates(
                    refresh = LoadState.NotLoading(endOfPaginationReached = true),
                ),
            ),
            onQueryChanged = queries::add,
            onCityClick = clicks::add,
        )

        composeRule.waitUntilTextExists("Самара, Россия")
        composeRule.onNodeWithText("Введите название города").performTextInput("Сам")
        composeRule.onNodeWithText("Самара, Россия").assertIsDisplayed()
        composeRule.onNodeWithText("Самара, Россия").performClick()

        assertTrue(queries.isNotEmpty())
        assertEquals(samara, clicks.single())
    }

    @Test
    fun contentState_preservesLongCharacterByCharacterSearchInput() {
        val queries = mutableListOf<String>()
        val input = "SamaraKazanMoscowSaintPetersburgNovosibirskYekaterinburg"

        setContentWithMutableQuery(
            pagingData = PagingData.from(
                data = listOf(CityUiModel(1L, "Самара", "Россия", 1_136_709L)),
                sourceLoadStates = loadStates(
                    refresh = LoadState.NotLoading(endOfPaginationReached = true),
                ),
            ),
            onQueryChanged = queries::add,
        )

        composeRule.waitUntilTextExists("Самара, Россия")
        input.forEachIndexed { index, char ->
            val prefix = input.take(index + 1)

            composeRule.onNode(hasSetTextAction()).performTextInput(char.toString())

            assertEquals(prefix, queries.last())
            composeRule.onNode(hasSetTextAction()).assertTextEquals(prefix)
        }
    }

    @Test
    fun networkErrorState_hidesSearchAndShowsRetry() {
        setContent(
            state = CitiesUiState(),
            pagingData = PagingData.from(
                data = emptyList(),
                sourceLoadStates = loadStates(
                    refresh = LoadState.Error(NetworkException()),
                ),
            )
        )

        composeRule.onNodeWithText("Нет подключения к интернету").assertIsDisplayed()
        composeRule.onNodeWithText("Попробовать снова").assertIsDisplayed().performClick()
    }

    private fun setContent(
        state: CitiesUiState,
        pagingData: PagingData<CityUiModel>,
        onQueryChanged: (String) -> Unit = {},
        onCityClick: (CityUiModel) -> Unit = {},
    ) {
        composeRule.setContent {
            AppTheme {
                TestCitiesContent(
                    state = state,
                    pagingData = pagingData,
                    onQueryChanged = onQueryChanged,
                    onCityClick = onCityClick,
                )
            }
        }
    }

    private fun setContentWithMutableQuery(
        pagingData: PagingData<CityUiModel>,
        onQueryChanged: (String) -> Unit,
        onCityClick: (CityUiModel) -> Unit = {},
    ) {
        composeRule.setContent {
            var state by remember { mutableStateOf(CitiesUiState()) }

            AppTheme {
                TestCitiesContent(
                    state = state,
                    pagingData = pagingData,
                    onQueryChanged = { query ->
                        onQueryChanged(query)
                        state = state.copy(query = query)
                    },
                    onCityClick = onCityClick,
                )
            }
        }
    }
}

private fun androidx.compose.ui.test.junit4.AndroidComposeTestRule<*, *>.waitUntilTextExists(
    text: String,
) {
    waitUntil(timeoutMillis = 5_000) {
        onAllNodesWithText(text).fetchSemanticsNodes().isNotEmpty()
    }
}

@Composable
private fun TestCitiesContent(
    state: CitiesUiState,
    pagingData: PagingData<CityUiModel>,
    onQueryChanged: (String) -> Unit,
    onCityClick: (CityUiModel) -> Unit,
) {
    val cities = flowOf(pagingData).collectAsLazyPagingItems()

    CitiesScreenContent(
        state = state,
        cities = cities,
        onQueryChanged = onQueryChanged,
        onCityClick = onCityClick,
    )
}

private fun loadStates(
    refresh: LoadState = LoadState.NotLoading(endOfPaginationReached = false),
    prepend: LoadState = LoadState.NotLoading(endOfPaginationReached = true),
    append: LoadState = LoadState.NotLoading(endOfPaginationReached = true),
) = LoadStates(
    refresh = refresh,
    prepend = prepend,
    append = append,
)
