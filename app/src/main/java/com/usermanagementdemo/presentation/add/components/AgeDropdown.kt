package com.usermanagementdemo.presentation.add.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.usermanagementdemo.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AgeDropdown(
    selectedAge: Int,
    onAgeSelected: (Int) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }
    val ageRange = (18..50).toList()

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = it }
    ) {
        OutlinedTextField(
            value = selectedAge.toString(),
            onValueChange = {},
            readOnly = true,
            label = { Text(stringResource(R.string.age)) },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
            modifier = Modifier
                .fillMaxWidth()
                .menuAnchor(MenuAnchorType.PrimaryNotEditable, true)
        )

        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            ageRange.forEach { age ->
                DropdownMenuItem(
                    text = { Text(age.toString()) },
                    onClick = {
                        onAgeSelected(age)
                        expanded = false
                    }
                )
            }
        }
    }
}