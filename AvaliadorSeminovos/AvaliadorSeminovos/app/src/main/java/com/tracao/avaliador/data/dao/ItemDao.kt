package com.tracao.avaliador.data.dao

import androidx.room.*
import com.tracao.avaliador.data.entity.ItemEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ItemDao {
  @Query("SELECT * FROM items WHERE active = 1 ORDER BY name")
  fun observeActive(): Flow<List<ItemEntity>>

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun upsert(item: ItemEntity): Long

  @Delete suspend fun delete(item: ItemEntity)
}
