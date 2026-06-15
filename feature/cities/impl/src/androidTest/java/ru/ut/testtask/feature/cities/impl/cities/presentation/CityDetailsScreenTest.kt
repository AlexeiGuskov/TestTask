package ru.ut.testtask.feature.cities.impl.cities.presentation

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import org.junit.Rule
import org.junit.Test
import ru.ut.testtask.core.ui.theme.AppTheme
import ru.ut.testtask.feature.cities.impl.citydetail.presentation.CityDetailsContent
import ru.ut.testtask.feature.cities.impl.citydetail.presentation.model.CityDetailsState

class CityDetailsScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    private val testState = CityDetailsState(
        id = 1L,
        name = "Москва",
        country = "Россия",
        population = "12 500 000"
    )

    @Test
    fun cityDetailsScreen_displaysCityName() {
        composeTestRule.setContent {
            AppTheme {
                CityDetailsContent(
                    state = testState,
                    onBackClick = {},
                    onSearchInfoClick = {}
                )
            }
        }

        composeTestRule.onNodeWithText("Москва").assertIsDisplayed()
    }

    @Test
    fun cityDetailsScreen_displaysCountry() {
        composeTestRule.setContent {
            AppTheme {
                CityDetailsContent(
                    state = testState,
                    onBackClick = {},
                    onSearchInfoClick = {}
                )
            }
        }

        composeTestRule.onNodeWithText("Россия").assertIsDisplayed()
    }

    @Test
    fun cityDetailsScreen_displaysPopulation() {
        composeTestRule.setContent {
            AppTheme {
                CityDetailsContent(
                    state = testState,
                    onBackClick = {},
                    onSearchInfoClick = {}
                )
            }
        }

        composeTestRule.onNodeWithText("12 500 000 чел").assertIsDisplayed()
    }
}
