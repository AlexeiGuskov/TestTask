package ru.ut.testtask.core.ui.component

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import ru.ut.testtask.R
import ru.ut.testtask.core.ui.theme.AppTheme

@Composable
fun AppSearchField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    hint: String = stringResource(R.string.input_city_name),
    trailingIcon: @Composable (() -> Unit)? = null,
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier
            .fillMaxWidth()
            .height(56.dp),

        singleLine = true,

        textStyle = AppTheme.typography.input,

        placeholder = {
            Text(
                text = hint,
                style = AppTheme.typography.inputHint
            )
        },

        trailingIcon = trailingIcon,

        shape = RoundedCornerShape(16.dp),

        colors = OutlinedTextFieldDefaults.colors(
            focusedContainerColor = AppTheme.colors.inputBackground,
            unfocusedContainerColor = AppTheme.colors.inputBackground,

            focusedTextColor = AppTheme.colors.textPrimary,
            unfocusedTextColor = AppTheme.colors.textPrimary,

            focusedPlaceholderColor = AppTheme.colors.textHint,
            unfocusedPlaceholderColor = AppTheme.colors.textHint,

            cursorColor = AppTheme.colors.primary,

            focusedBorderColor = AppTheme.colors.primary,
            unfocusedBorderColor = Color.Transparent,

            disabledBorderColor = Color.Transparent,
            errorBorderColor = Color.Red,
        )
    )
}
