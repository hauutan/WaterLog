package com.example.waterlog.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

// @Database says: which tables exist (entities), and the version number.
@Database(entities = [WaterEntry::class], version = 1, exportSchema = false)
// "abstract" = we don't write the full body; Room generates it for us.
abstract class WaterDatabase : RoomDatabase() {
    // Gives access to the DAO, so we can call insert/delete/getAllEntries
    abstract fun waterDao(): WaterDao

    // "companion object" = things that belong to the class itself, not to one object (like "static" in Java)
    companion object {
        // Stores the ONE database object. "?" means it can be null (empty) at first.
        // @Volatile = all threads always see the latest value (helps avoid mix-ups).
        @Volatile
        private var Instance: WaterDatabase? = null

        // Returns the database. This pattern is called a "Singleton" = only one copy exists in the whole app.
        fun getDatabase(context: Context): WaterDatabase {
            // "?:" if Instance is NOT null, use it; otherwise run the code after it.
            // "synchronized" = only one thread can enter at a time, so we never create two databases.
            return Instance ?: synchronized(this) {
                // Build the database. The file on the phone is named "water_database".
                Room.databaseBuilder(context, WaterDatabase::class.java, "water_database")
                    .build()
                    .also { Instance = it } // "also" = save the new database into Instance, then return it
            }
        }
    }
}
