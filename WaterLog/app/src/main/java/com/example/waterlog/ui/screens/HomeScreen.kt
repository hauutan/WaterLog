package com.example.waterlog.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.clickable
import androidx.compose.ui.tooling.preview.Preview
import com.example.waterlog.data.WaterEntry
import com.example.waterlog.ui.WaterViewModel


@Composable
fun HomeScreen(navController: NavController, viewModel: WaterViewModel) {
    // collectAsState = watch the entries Flow. Whenever the list changes, this screen redraws it as a state object.
    val entries by viewModel.entries.collectAsState()
    // sumOf = add up the "amount" of every entry to get the total
    val totalWater = entries.sumOf { it.amount }

    // Scaffold = a basic screen layout. "padding" is the safe space it gives us (avoids status bar overlap).
    Scaffold { padding ->
        Column(
            modifier = Modifier
                .padding(padding) // Use the safe space from Scaffold
                .padding(16.dp) // Add our own 16dp margin
                .fillMaxSize() // Take up the whole screen
        ) {
            Text(
                "Total water today",
                style = MaterialTheme.typography.bodyMedium // Use the theme's ready-made text style
            )
            // The big total number. "$totalWater" puts the variable's value inside the text (string template).
            Text(
                "$totalWater ml",
                style = MaterialTheme.typography.headlineLarge.copy(fontWeight = FontWeight.Bold), // Large + bold
                modifier = Modifier.padding(bottom = 24.dp) // Space below it
            )

            // Heading for the list
            Text(
                "Today's list (LazyColumn)",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(bottom = 8.dp)
            )

            // LazyColumn = scrollable list. "Lazy" means it only builds the rows we can see.
            LazyColumn(
                modifier = Modifier.weight(1f) // Take all leftover space so the button stays at the bottom
            ) {
                // items(entries) = repeat the block below once for each entry in the list
                items(entries) { entry ->
                    // Card = a box with a background and slight shadow
                    Card(
                        modifier = Modifier
                            .fillMaxWidth() // Full width
                            .padding(vertical = 4.dp) // Small gap above and below each card
                            .clickable { // Runs when the user taps this card
                                viewModel.selectEntry(entry) // Remember which entry was tapped
                                navController.navigate("detail") // Go to the Detail screen
                            }
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp), // Space inside the card
                            horizontalArrangement = Arrangement.SpaceBetween, // Push one text left, the other right
                            verticalAlignment = Alignment.CenterVertically // Center items up/down
                        ) {
                            Text(entry.type) // Left side: drink type
                            Text("${entry.amount} ml") // Right side: amount ("${}" lets us put an expression in text)
                        }
                    }
                }
            }

            // Button to open the Add screen
            Button(
                onClick = { navController.navigate("add") }, // Go to the screen named "add"
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp)
            ) {
                Text("+ Add water") // The text shown on the button
            }
        }
    }
}



//===beyond this part is for the preview, no need presentation===

@Composable
fun HomeScreenContent(
    entries: List<WaterEntry>,
    onEntryClick: (WaterEntry) -> Unit = {},
    onAddClick: () -> Unit = {}
) {
    val totalWater = entries.sumOf { it.amount }

    Scaffold { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize()
        ) {
            Text(
                "Total water today",
                style = MaterialTheme.typography.bodyMedium
            )
            Text(
                "$totalWater ml",
                style = MaterialTheme.typography.headlineLarge.copy(fontWeight = FontWeight.Bold),
                modifier = Modifier.padding(bottom = 24.dp)
            )

            Text(
                "Today's list (LazyColumn)",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(bottom = 8.dp)
            )

            LazyColumn(
                modifier = Modifier.weight(1f)
            ) {
                items(entries) { entry ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                            .clickable { onEntryClick(entry) }
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(entry.type)
                            Text("${entry.amount} ml")
                        }
                    }
                }
            }

            Button(
                onClick = onAddClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp)
            ) {
                Text("+ Add water")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun HomeScreenPreview() {
    val sampleEntries = listOf(
        WaterEntry(type = "Water", amount = 250),
        WaterEntry(type = "Green Tea", amount = 200),
        WaterEntry(type = "Sparkling Water", amount = 330)
    )

    MaterialTheme {
        HomeScreenContent(entries = sampleEntries)
    }
}