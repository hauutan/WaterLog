package com.example.waterlog.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

// DAO = Data Access Object. It lists every way the app can read/change the database.
// It's an "interface": we only describe the functions, Room builds the real code behind the scenes.
@Dao
interface WaterDao {
    // Adds a new row. "suspend" = this function can pause and run in the background,
    // so the screen doesn't freeze while the database works. It must be called from a coroutine.
    @Insert
    suspend fun insert(entry: WaterEntry)

    // It returns a Flow, so whenever the table changes, the new list is sent automatically.
    // It is NOT "suspend" because a Flow already works in the background by itself.
    @Query("SELECT * FROM water_entries ORDER BY timestamp DESC")
    fun getAllEntries(): Flow<List<WaterEntry>>

    // Changes an existing row (Room finds it using the primary key "id")
    @Update
    suspend fun update(entry: WaterEntry)

    // Removes a row from the table (also found using the primary key "id")
    @Delete
    suspend fun delete(entry: WaterEntry)


}
