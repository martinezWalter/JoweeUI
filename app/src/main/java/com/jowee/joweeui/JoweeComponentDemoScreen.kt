package com.jowee.joweeui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.ui.Alignment
import androidx.compose.ui.tooling.preview.Preview
import com.jowee.jowee_ui_components.components.jbutton.JButton
import com.jowee.jowee_ui_components.components.jcheckbox.JCheck
import com.jowee.jowee_ui_components.components.jdropdown.JDropdown
import com.jowee.jowee_ui_components.theme.core.JStyle
import com.jowee.jowee_ui_components.theme.core.JTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun JoweeComponentsDemoScreen() {

    Scaffold(
        topBar = {

        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            // Botones
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                JButton(
                    text = "Button 1",
                    onClick = {}
                )

                JButton(
                    text = "Button 2",
                    onClick = {},
                    style = JStyle.Urban
                )
            }

            // Dropdown
            JDropdown(
                options = listOf(
                    "Opción 1",
                    "Opción 2",
                    "Opción 3"
                ),
                onItemSelected = { selected ->
                    println("Seleccionado: $selected")
                }
            )

            // Checkbox
            JCheck(
                text = "Acepto los términos y condiciones",
                onCheckedChange = { checked ->
                    println("Estado: $checked")
                }
            )
        }

    }
}

@Preview(
    showBackground = true,
    showSystemUi = true,
    name = "JoweeUI Demo"
)
@Composable
fun JoweeComponentsDemoPreview() {
    MaterialTheme {
        JTheme.Provide(
            style = JStyle.Urban
        ) {
            JoweeComponentsDemoScreen()
        }
    }
}