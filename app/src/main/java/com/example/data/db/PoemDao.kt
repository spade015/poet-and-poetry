package com.example.data.db

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface PoemDao {
    @Query("SELECT * FROM poems ORDER BY timestamp DESC")
    fun getAllPoems(): Flow<List<PoemEntity>>

    @Query("SELECT * FROM poems WHERE isFavorite = 1 ORDER BY timestamp DESC")
    fun getFavoritePoems(): Flow<List<PoemEntity>>

    @Query("SELECT * FROM poems WHERE id = :id LIMIT 1")
    suspend fun getPoemById(id: Long): PoemEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPoem(poem: PoemEntity): Long

    @Update
    suspend fun updatePoem(poem: PoemEntity)

    @Delete
    suspend fun deletePoem(poem: PoemEntity)

    @Query("DELETE FROM poems WHERE id = :id")
    suspend fun deletePoemById(id: Long)

    @Query("UPDATE poems SET isFavorite = :isFavorite WHERE id = :id")
    suspend fun setFavorite(id: Long, isFavorite: Boolean)

    @Query("UPDATE poems SET cardTheme = :cardTheme WHERE id = :id")
    suspend fun updateCardTheme(id: Long, cardTheme: String)
}
