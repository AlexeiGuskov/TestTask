package ru.ut.testtask.feature.cities.impl.cities.presentation

import androidx.compose.foundation.layout.Column
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import ru.ut.testtask.core.ui.theme.AppTheme
import ru.ut.testtask.feature.cities.impl.cities.presentation.component.CityItem
import ru.ut.testtask.feature.cities.impl.cities.presentation.model.CityUiModel

class CitiesScreenContentTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    private val moscow = CityUiModel(
        id = 1L,
        name = "Moscow",
        country = "Russia",
        population = 12_000_000L,
    )

    private val kazan = CityUiModel(
        id = 2L,
        name = "Kazan",
        country = "Russia",
        population = 1_300_000L,
    )

    @Test
    fun cityItem_displaysCityNameAndCountry() {
        composeTestRule.setContent {
            AppTheme {
                CityItem(city = moscow, onClick = {})
            }
        }

        composeTestRule.onNodeWithText("Moscow, Russia").assertIsDisplayed()
    }

    @Test
    fun cityItem_clickInvokesCallback() {
        var clicked = false
        composeTestRule.setContent {
            AppTheme {
                CityItem(city = moscow, onClick = { clicked = true })
            }
        }

        composeTestRule.onNodeWithText("Moscow, Russia").performClick()
        assertTrue(clicked)
    }

    @Test
    fun cityItem_multipleCities_displayedCorrectly() {
        composeTestRule.setContent {
            AppTheme {
                Column {
                    CityItem(city = moscow, onClick = {})
                    CityItem(city = kazan, onClick = {})
                }
            }
        }

        composeTestRule.onNodeWithText("Moscow, Russia").assertIsDisplayed()
        composeTestRule.onNodeWithText("Kazan, Russia").assertIsDisplayed()
    }
}
