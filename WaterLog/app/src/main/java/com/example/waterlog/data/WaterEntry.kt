package com.example.waterlog.data

import androidx.room.Entity
import androidx.room.PrimaryKey

// @Entity turns this class into a table. Each WaterEntry object = one row in the table.
// tableName sets the table's name inside the database.
@Entity(tableName = "water_entries")
// "data class" = a class made just to hold data (Kotlin auto-creates helpful functions like equals and copy)
data class WaterEntry(
    // Primary key = unique ID of each row. autoGenerate = Room picks the next number for us (1, 2, 3...).
    // "= 0" is a default; Room replaces it when inserting.
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val amount: Int, // How much was drunk, in ml (whole number)
    val type: String, // The drink type, like "Water", "Tea" or "Coffee" (text)
    val timestamp: Long = System.currentTimeMillis()  // When it was added to the database (in milliseconds)
)
