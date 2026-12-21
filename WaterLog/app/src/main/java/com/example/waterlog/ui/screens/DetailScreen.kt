package com.example.waterlog.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.waterlog.data.WaterEntry
import com.example.waterlog.ui.WaterViewModel


@Composable
fun DetailScreen(navController: NavController, viewModel: WaterViewModel) {
    // Get the entry that Home saved with selectEntry(). It can be null (nothing selected), so we check below.
    val entry = viewModel.selectedEntry

    // Scaffold = basic screen layout
    Scaffold { padding ->
        Column(
            modifier = Modifier
                .padding(padding) // Safe space from Scaffold
                .padding(16.dp) // Our own margin
                .fillMaxSize()
        ) {
            // "Null check": only show the details if an entry really exists.
            // After this check, Kotlin knows "entry" is not null ("smart cast"), so it's safe to use.
            if (entry != null) {
                Text("Drink type", style = MaterialTheme.typography.bodyMedium) // Small label
                Text(
                    entry.type, // The drink type of this entry
                    style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold) // Big + bold
                )

                Spacer(Modifier.height(16.dp)) // Gap

                Text("Amount", style = MaterialTheme.typography.bodyMedium) // Small label
                Text(
                    "${entry.amount} ml", // Amount with the unit
                    style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold)
                )

                Spacer(Modifier.height(8.dp)) // Smaller gap
                Text(
                    "Details of one water entry",
                    style = MaterialTheme.typography.bodySmall, // Small text
                    color = MaterialTheme.colorScheme.onSurfaceVariant // A softer (greyish) theme color
                )

                // Flexible empty space that pushes the Delete button to the bottom
                Spacer(Modifier.weight(1f))

                // OutlinedButton = a button with just an outline (no filled background)
                OutlinedButton(
                    onClick = {
                        viewModel.deleteEntry(entry) // Delete this entry from the database
                        navController.popBackStack() // Go back to the Home screen
                    },
                    modifier = Modifier.fillMaxWidth(),
                    // Make the text red using the theme's "error" color, to warn it's a delete action
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = MaterialTheme.colorScheme.error)
                ) {
                    Text("Delete")
                }
            } else {
                // If nothing is selected, show a simple message instead
                Text("No entry selected")
            }
        }
    }
}



//===beyond this part is for the preview, no need presentation===


@Composable
fun DetailScreenContent(
    entry: WaterEntry?,
    onDeleteClick: (WaterEntry) -> Unit = {}
) {
    Scaffold { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize()
        ) {
            if (entry != null) {
                Text("Drink type", style = MaterialTheme.typography.bodyMedium)
                Text(
                    entry.type,
                    style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold)
                )

                Spacer(Modifier.height(16.dp))

                Text("Amount", style = MaterialTheme.typography.bodyMedium)
                Text(
                    "${entry.amount} ml",
                    style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold)
                )

                Spacer(Modifier.height(8.dp))
                Text(
                    "Details of one water entry",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Spacer(Modifier.weight(1f))

                OutlinedButton(
                    onClick = { onDeleteClick(entry) },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = MaterialTheme.colorScheme.error)
                ) {
                    Text("Delete")
                }
            } else {
                Text("No entry selected")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun DetailScreenPreview() {
    MaterialTheme {
        DetailScreenContent(
            entry = WaterEntry(type = "Water", amount = 500)
        )
    }
}