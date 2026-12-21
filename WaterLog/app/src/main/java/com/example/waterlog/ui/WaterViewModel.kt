package com.example.waterlog.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.waterlog.data.WaterDao
import com.example.waterlog.data.WaterDatabase
import com.example.waterlog.data.WaterEntry
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

// The ViewModel sits between the screens (UI) and the database. Screens ask it for data and actions.
// "private val dao" = it receives the DAO when created, and keeps it hidden from outside.
class WaterViewModel(private val dao: WaterDao) : ViewModel() {
    // These are "state" variables. When their value changes, Compose automatically redraws the screens using them.
    // "by" is a delegate: lets us write amount = "5" instead of amount.value = "5".
    var amount by mutableStateOf("") // What the user typed in the amount box (kept as text)
    var selectedType by mutableStateOf("Water") // The chosen drink type, starts as "Water"
    var errorMessage by mutableStateOf("") // Text of the error to show; empty means no error
    var selectedEntry by mutableStateOf<WaterEntry?>(null) // The entry the user tapped. "?" = can be null (none selected)

    // Private, changeable list of entries. It starts as an empty list.
    // The underscore "_" is a common naming habit for the private, changeable version.
    private val _entries = MutableStateFlow<List<WaterEntry>>(emptyList())
    // Public, read-only version. Screens can watch it but can't change it (safer).
    val entries: StateFlow<List<WaterEntry>> = _entries.asStateFlow()

    // "init" runs once when the ViewModel is created.
    init {
        // Start a background task (coroutine) inside the ViewModel's own scope
        viewModelScope.launch {
            // collect = keep listening to the database Flow. Every time the table changes,
            // the new list "it" arrives and we store it, so the screen updates automatically.
            dao.getAllEntries().collect {
                _entries.value = it
            }
        }
    }

    // Called when the user presses Save
    fun addEntry() {
        // toIntOrNull = turn text into a number, or give null if it isn't a valid number (like "abc" or empty)
        val amt = amount.toIntOrNull()
        // Validation: reject if not a number OR if it is zero/negative
        if (amt == null || amt <= 0) {
            errorMessage = "Please enter a valid number" // The screen will show this in a snackbar (small popup message)
            return // Stop here; don't save anything
        }
        // Saving to the database is slow work, so do it in a background coroutine
        viewModelScope.launch {
            dao.insert(WaterEntry(amount = amt, type = selectedType)) // Create a new row and insert it
            amount = "" // Clear the text box for next time
            errorMessage = "" // Clear any old error
        }
    }

    // Called when the user presses Delete on the detail screen
    fun deleteEntry(entry: WaterEntry) {
        viewModelScope.launch {
            dao.delete(entry) // Remove the row from the database
            selectedEntry = null // Nothing is selected anymore
        }
    }

    // Called when the user taps an item in the list. Remembers it so the detail screen can show it.
    fun selectEntry(entry: WaterEntry) {
        selectedEntry = entry
    }

    // A companion object holds things that belong to the class itself (not one object)
    companion object {
        // A ViewModel needs a DAO to be built, so we provide a "Factory" = a recipe for creating it
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            // initializer = the steps to build one WaterViewModel
            initializer {
                // Get the Application (the whole app object) from Android. "as" converts it to the right type.
                val application = this[androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as android.app.Application
                // Get the database, then get the DAO from it
                val dao = WaterDatabase.getDatabase(application).waterDao()
                WaterViewModel(dao) // Build the ViewModel and give it the DAO
            }
        }
    }
}
