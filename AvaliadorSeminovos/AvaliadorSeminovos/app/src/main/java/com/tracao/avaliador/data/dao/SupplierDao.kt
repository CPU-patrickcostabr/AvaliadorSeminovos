package com.tracao.avaliador.data.dao

import androidx.room.*
import com.tracao.avaliador.data.entity.SupplierEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface SupplierDao {
  @Query("SELECT * FROM suppliers ORDER BY name")
  fun observeAll(): Flow<List<SupplierEntity>>
  @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun upsert(s: SupplierEntity): Long
  @Delete suspend fun delete(s: SupplierEntity)
}
