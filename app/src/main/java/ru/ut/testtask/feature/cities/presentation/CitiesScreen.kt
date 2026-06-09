package ru.ut.testtask.feature.cities.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.paging.LoadState
import androidx.paging.compose.LazyPagingItems
import androidx.paging.compose.collectAsLazyPagingItems
import androidx.paging.compose.itemKey
import org.koin.androidx.compose.koinViewModel
import org.orbitmvi.orbit.compose.collectAsState
import ru.ut.testtask.feature.cities.presentation.model.CitiesUiState
import ru.ut.testtask.feature.cities.presentation.model.CityUiModel

@Composable
fun CitiesScreen(
    onCityClick: (CityUiModel) -> Unit,
) {
    val viewModel: CitiesViewModel = koinViewModel()

    val state by viewModel.collectAsState()
    val cities = viewModel.pagingData.collectAsLazyPagingItems()

    CitiesScreenContent(
        state = state,
        cities = cities,
        onQueryChanged = viewModel::onQueryChanged,
        onCityClick = onCityClick,
    )
}

@Composable
fun CitiesScreenContent(
    state: CitiesUiState,
    cities: LazyPagingItems<CityUiModel>,
    onQueryChanged: (String) -> Unit,
    onCityClick: (CityUiModel) -> Unit
) {
    Column {

        OutlinedTextField(
            value = state.query,
            onValueChange = onQueryChanged,
            placeholder = {
                Text("Введите город")
            },
            modifier = Modifier.fillMaxWidth()
        )

        CitiesContent(
            cities = cities,
            onCityClick = onCityClick
        )
    }
}

@Composable
private fun CitiesContent(
    cities: LazyPagingItems<CityUiModel>,
    onCityClick: (CityUiModel) -> Unit
) {

    when (val refresh = cities.loadState.refresh) {

        is LoadState.Loading -> {

            FullScreenLoader()
        }

        is LoadState.Error -> {

            ErrorScreen(
                onRetry = cities::retry
            )
        }

        is LoadState.NotLoading -> {

            CitiesList(
                cities = cities,
                onCityClick = onCityClick
            )
        }
    }
}

@Composable
fun ErrorScreen(onRetry: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Error", fontSize = 18.sp)
    }
}

@Composable
fun FullScreenLoader() {
    Box(
        modifier = Modifier
            .fillMaxSize(),
        contentAlignment = Alignment.Center,
    ) {
        CircularProgressIndicator(
            modifier =
                Modifier
                    .size(48.dp),
        )
    }
}

@Composable
fun CitiesList(cities: LazyPagingItems<CityUiModel>, onCityClick: (CityUiModel) -> Unit) {
    LazyColumn {

        items(
            count = cities.itemCount,
            key = cities.itemKey { item ->
                val absoluteIndex = cities.itemSnapshotList.indexOf(item)
                "${item.id}_$absoluteIndex"
            }
        ) { index ->

            val city = cities[index]

            city?.let {

                Text(city.name)

            }
        }
    }
}