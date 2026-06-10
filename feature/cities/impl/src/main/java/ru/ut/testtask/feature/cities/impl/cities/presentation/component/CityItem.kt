package ru.ut.testtask.feature.cities.impl.cities.presentation.component

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import ru.ut.testtask.feature.cities.impl.R
import ru.ut.testtask.core.ui.theme.AppTheme
import ru.ut.testtask.feature.cities.impl.cities.presentation.model.CityUiModel

@Composable
fun CityItem(
    city: CityUiModel,
    onClick: (CityUiModel) -> Unit
) {

    Column {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(64.dp)
                .clickable(
                    onClick = {
                        onClick.invoke(city)
                    }
                ),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Icon(
                painter = painterResource(R.drawable.ic_basic_outlined_pin),
                contentDescription = null,
                tint = AppTheme.colors.pinIcon,
                modifier = Modifier.size(24.dp),
            )

            Spacer(Modifier.width(16.dp))

            Text(
                text = "${city.name}, ${city.country}",
                style = MaterialTheme.typography.bodyLarge.copy(
                    fontWeight = FontWeight.SemiBold
                )
            )
        }

        HorizontalDivider(
            color = AppTheme.colors.divider
        )
    }
}