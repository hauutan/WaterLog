package com.example.waterlog.ui.screens

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.tooling.preview.Preview
import kotlinx.coroutines.launch
import com.example.waterlog.ui.WaterViewModel

// @OptIn = "I know the dropdown menu uses an experimental feature, and I accept that."
@OptIn(ExperimentalMaterial3Api::class)


@Composable
fun AddWaterScreen(navController: NavController, viewModel: WaterViewModel) {
    val types = listOf("Water", "Tea", "Coffee") // The choices for the dropdown menu
    // "remember" keeps the value when the screen redraws. mutableStateOf makes Compose redraw when it changes.
    // expanded = is the dropdown menu open or not (true/false)
    var expanded by remember { mutableStateOf(false) }
    // Holds the state of the snackbar (the small popup message at the bottom)
    val snackbarHostState = remember { SnackbarHostState() }
    // A coroutine scope tied to this screen (created here but not used later in this file)
    val scope = rememberCoroutineScope()

    // LaunchedEffect = run code when the screen appears AND whenever the "key" (errorMessage) changes.
    // Here it watches the error message from the ViewModel.
    LaunchedEffect(viewModel.errorMessage) {
        // Checks if the "errorMessage" string contains any text
        if (viewModel.errorMessage.isNotEmpty()) {
            snackbarHostState.showSnackbar(viewModel.errorMessage) // ...show it as a popup
            viewModel.errorMessage = "" // ...then clear it so it isn't shown again
        }
    }

    // Scaffold = basic screen layout. We tell it where to show snackbars.
    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize()
        ) {
            Text("Amount (ml)", style = MaterialTheme.typography.bodyMedium) // Label above the box

            OutlinedTextField(
                value = viewModel.amount, // The text to show comes from the ViewModel
                onValueChange = { viewModel.amount = it }, // When the we type, save the new text ("it") in the ViewModel
                placeholder = { Text("250") }, // Grey hint text shown when the box is empty
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number), // Show the number keyboard
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(16.dp)) // Empty gap of 16dp

            Text("Drink type", style = MaterialTheme.typography.bodyMedium)
            // ExposedDropdownMenuBox = a box that combines a text field + a pop-up menu
            ExposedDropdownMenuBox(
                expanded = expanded, // Is the menu open right now?
                onExpandedChange = { expanded = !expanded } // When tapped, flip open/closed (! means "not")
            ) {
                // The box that shows the current choice
                OutlinedTextField(
                    value = viewModel.selectedType, // Show the chosen drink type
                    onValueChange = {}, // Do nothing: the user can't type here, only pick from the menu
                    readOnly = true, // Block typing
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) }, // The little arrow on the right
                    modifier = Modifier
                        .menuAnchor() // Tells the menu "pop up attached to this box"
                        .fillMaxWidth()
                )
                // The pop-up list of choices
                ExposedDropdownMenu(
                    expanded = expanded, // Visible only when expanded is true
                    onDismissRequest = { expanded = false } // Close when the user taps outside
                ) {
                    // forEach = repeat for every type in the list ("it" is named "type" here)
                    types.forEach { type ->
                        DropdownMenuItem(
                            text = { Text(type) }, // The label of this menu item
                            onClick = {
                                viewModel.selectedType = type // Save the chosen type in the ViewModel
                                expanded = false // Close the menu
                            }
                        )
                    }
                }
            }

            // A flexible empty space that pushes the Save button to the bottom
            Spacer(Modifier.weight(1f))

            Button(
                onClick = {
                    viewModel.addEntry() // Validate the amount and save it to the database
                    // "viewModel.errorMessage" is in LaunchedEffect above, to check if its status changes. If there is no error, the entry was accepted, so go back to the previous screen (Home)
                    if (viewModel.errorMessage.isEmpty()) {
                        navController.popBackStack()
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Save")
            }
        }
    }
}





//===beyond this part is for the preview, no need presentation===

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddWaterScreenContent(
    amount: String,
    onAmountChange: (String) -> Unit,
    selectedType: String,
    onTypeSelected: (String) -> Unit,
    types: List<String> = listOf("Water", "Tea", "Coffee"),
    snackbarHostState: SnackbarHostState = remember { SnackbarHostState() },
    onSaveClick: () -> Unit = {}
) {
    var expanded by remember { mutableStateOf(false) }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize()
        ) {
            Text("Amount (ml)", style = MaterialTheme.typography.bodyMedium)
            OutlinedTextField(
                value = amount,
                onValueChange = onAmountChange,
                placeholder = { Text("250") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(16.dp))

            Text("Drink type", style = MaterialTheme.typography.bodyMedium)
            ExposedDropdownMenuBox(
                expanded = expanded,
                onExpandedChange = { expanded = !expanded }
            ) {
                OutlinedTextField(
                    value = selectedType,
                    onValueChange = {},
                    readOnly = true,
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                    modifier = Modifier
                        .menuAnchor()
                        .fillMaxWidth()
                )
                ExposedDropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {
                    types.forEach { type ->
                        DropdownMenuItem(
                            text = { Text(type) },
                            onClick = {
                                onTypeSelected(type)
                                expanded = false
                            }
                        )
                    }
                }
            }

            Spacer(Modifier.weight(1f))

            Button(
                onClick = onSaveClick,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Save")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun AddWaterScreenPreview() {
    MaterialTheme {
        AddWaterScreenContent(
            amount = "250",
            onAmountChange = {},
            selectedType = "Water",
            onTypeSelected = {}
        )
    }
}