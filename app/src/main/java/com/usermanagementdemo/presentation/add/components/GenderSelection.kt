package com.usermanagementdemo.presentation.add.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.usermanagementdemo.R

@Composable
fun GenderSelection(
    selectedGender: String,
    onGenderSelected: (String) -> Unit
) {
    val maleLabel = stringResource(R.string.male)
    val femaleLabel = stringResource(R.string.female)
    val genderOptions = listOf(
        "Male" to maleLabel,
        "Female" to femaleLabel
    )

    Column {
        Text(
            text = stringResource(R.string.gender),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(modifier = Modifier.height(8.dp))
        Row(
            horizontalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            genderOptions.forEach { (genderKey, genderLabel) ->
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    RadioButton(
                        selected = selectedGender == genderKey,
                        onClick = { onGenderSelected(genderKey) }
                    )
                    Text(
                        text = genderLabel,
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        }
    }
}