package ru.ut.testtask.feature.cities.impl.cities.presentation.model

import androidx.compose.runtime.Immutable

@Immutable
data class CitiesUiState(
    val query: String = "",
)