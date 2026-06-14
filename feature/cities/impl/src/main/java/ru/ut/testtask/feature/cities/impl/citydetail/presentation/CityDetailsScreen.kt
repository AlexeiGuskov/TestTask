package ru.ut.testtask.feature.cities.impl.citydetail.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import org.koin.androidx.compose.koinViewModel
import org.orbitmvi.orbit.compose.collectAsState
import org.orbitmvi.orbit.compose.collectSideEffect
import ru.ut.testtask.core.ui.component.AppButton
import ru.ut.testtask.core.ui.theme.AppTheme
import ru.ut.testtask.feature.cities.impl.R
import ru.ut.testtask.feature.cities.impl.citydetail.presentation.model.CityDetailsSideEffect
import ru.ut.testtask.feature.cities.impl.citydetail.presentation.model.CityDetailsState

@Composable
fun CityDetailsScreen(
    onBackClick: () -> Unit,
) {
    val viewModel: CityDetailsViewModel = koinViewModel()

    val state by viewModel.collectAsState()

    val uriHandler = LocalUriHandler.current

    viewModel.collectSideEffect { effect ->

        when (effect) {

            is CityDetailsSideEffect.OpenBrowser -> uriHandler.openUri(effect.url)

            CityDetailsSideEffect.Back           -> onBackClick.invoke()
        }
    }

    CityDetailsContent(
        state = state,
        onBackClick = viewModel::onBackClicked,
        onSearchInfoClick = viewModel::onSearchInfoClicked,
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CityDetailsContent(
    state: CityDetailsState,
    onBackClick: () -> Unit,
    onSearchInfoClick: () -> Unit,
) {

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = stringResource(R.string.city_info_title),
                        style = AppTheme.typography.screenTitle,
                        textAlign = TextAlign.Center,
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            painter = painterResource(R.drawable.ic_arrow_left),
                            contentDescription = "Navigate back"
                        )
                    }
                },
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .consumeWindowInsets(padding)
                .padding(
                    top = 18.dp,
                    bottom = 16.dp,
                    start = 16.dp,
                    end = 16.dp,
                )
        ) {
            Column(
                modifier = Modifier
                    .weight(1f),
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {

                InfoRow(
                    title = stringResource(R.string.city_label),
                    value = state.name,
                )


                InfoRow(
                    title = stringResource(R.string.country_label),
                    value = state.country,
                )

                InfoRow(
                    title = stringResource(R.string.population_label),
                    value = stringResource(
                        R.string.population_value_label,
                        state.population,
                    ),
                )
            }

            AppButton(
                text = stringResource(R.string.search_city_info_title),
                onClick = onSearchInfoClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
            )
        }
    }
}

@Composable
private fun InfoRow(
    title: String,
    value: String
) {

    Column {

        Text(
            text = title,
            style = AppTheme.typography.body,
        )

        Spacer(
            modifier = Modifier.height(2.dp)
        )

        Text(
            text = value,
            style = AppTheme.typography.bodyRegular,
        )
    }
}
