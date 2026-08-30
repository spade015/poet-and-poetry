package com.example.data.db

import kotlinx.coroutines.flow.Flow

class PoemRepository(private val poemDao: PoemDao) {
    val allPoems: Flow<List<PoemEntity>> = poemDao.getAllPoems()
    val favoritePoems: Flow<List<PoemEntity>> = poemDao.getFavoritePoems()

    suspend fun getPoemById(id: Long): PoemEntity? = poemDao.getPoemById(id)

    suspend fun insertPoem(poem: PoemEntity): Long = poemDao.insertPoem(poem)

    suspend fun deletePoem(poem: PoemEntity) = poemDao.deletePoem(poem)

    suspend fun deletePoemById(id: Long) = poemDao.deletePoemById(id)

    suspend fun toggleFavorite(id: Long, currentStatus: Boolean) {
        poemDao.setFavorite(id, !currentStatus)
    }

    suspend fun updateCardTheme(id: Long, cardTheme: String) {
        poemDao.updateCardTheme(id, cardTheme)
    }
}
