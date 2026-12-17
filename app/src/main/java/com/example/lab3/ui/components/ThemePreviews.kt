package com.example.lab3.ui.components

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.lab3.ui.theme.AppTheme

@Preview(name = "Light", showBackground = true)
@Preview(name = "Dark", uiMode = Configuration.UI_MODE_NIGHT_YES, showBackground = true)
annotation class ThemePreviews

@ThemePreviews
@Composable
private fun KitButtonPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            Row(
                modifier = Modifier.padding(16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                KitButton("Filled", onClick = {})
                KitButton("Tonal", onClick = {}, style = KitButtonStyle.Tonal)
                KitButton("Outlined", onClick = {}, style = KitButtonStyle.Outlined)
            }
        }
    }
}

@ThemePreviews
@Composable
private fun KitTextFieldNormalPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            Column(modifier = Modifier.padding(16.dp)) {
                KitTextField(
                    value = "Juan",
                    onValueChange = {},
                    label = "Name"
                )
            }
        }
    }
}

@ThemePreviews
@Composable
private fun KitTextFieldErrorPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            Column(modifier = Modifier.padding(16.dp)) {
                KitTextField(
                    value = "",
                    onValueChange = {},
                    label = "Name",
                    errorMessage = "Name is required"
                )
            }
        }
    }
}

@ThemePreviews
@Composable
private fun StatusChipPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            Row(
                modifier = Modifier.padding(16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                StatusChip(Status.Pending)
                StatusChip(Status.Active)
                StatusChip(Status.Done)
            }
        }
    }
}

@ThemePreviews
@Composable
private fun KitCardCollapsedPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            Column(modifier = Modifier.padding(16.dp)) {
                KitCard(
                    title = "Design System Audit",
                    subtitle = "Tap to inspect details",
                    expanded = false,
                    onExpandedChange = {},
                    trailing = { StatusChip(Status.Pending) }
                ) {
                    Text("Hidden details", style = MaterialTheme.typography.bodyMedium)
                }
            }
        }
    }
}

@ThemePreviews
@Composable
private fun KitCardExpandedPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            Column(modifier = Modifier.padding(16.dp)) {
                KitCard(
                    title = "Design System Audit",
                    subtitle = "Light & dark schemes verified",
                    expanded = true,
                    onExpandedChange = {},
                    trailing = { StatusChip(Status.Active) }
                ) {
                    Text(
                        text = "All four reusable components follow MaterialTheme tokens without hardcoded colors.",
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        }
    }
}