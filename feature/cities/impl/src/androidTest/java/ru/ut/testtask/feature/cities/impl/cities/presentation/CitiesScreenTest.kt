package ru.ut.testtask.feature.cities.impl.cities.presentation

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import org.junit.Rule
import org.junit.Test
import ru.ut.testtask.core.ui.theme.AppTheme
import ru.ut.testtask.feature.cities.impl.cities.presentation.component.CityItem
import ru.ut.testtask.feature.cities.impl.cities.presentation.model.CityUiModel

class CitiesScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    private val city = CityUiModel(
        id = 1L,
        name = "Москва",
        country = "Россия",
        population = 12_500_000L
    )

    @Test
    fun cityItem_displaysCityNameAndCountry() {
        composeTestRule.setContent {
            AppTheme {
                CityItem(city = city, onClick = {})
            }
        }

        composeTestRule.onNodeWithText("Москва, Россия").assertIsDisplayed()
    }

    @Test
    fun cityItem_clickInvokesCallback() {
        var clicked = false
        composeTestRule.setContent {
            AppTheme {
                CityItem(city = city, onClick = { clicked = true })
            }
        }

        composeTestRule.onNodeWithText("Москва, Россия").performClick()
        org.junit.Assert.assertTrue(clicked)
    }
}
