package com.tracao.avaliador.data.dao

import androidx.room.*
import com.tracao.avaliador.data.entity.EvaluationEntity
import com.tracao.avaliador.data.entity.EvaluationItemEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface EvaluationDao {
  @Query("SELECT * FROM evaluations ORDER BY createdAt DESC")
  fun observeAll(): Flow<List<EvaluationEntity>>

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insert(e: EvaluationEntity): Long

  @Update suspend fun update(e: EvaluationEntity)

  @Transaction
  @Query("SELECT * FROM evaluation_items WHERE evaluationId = :id ORDER BY id")
  fun observeItems(id: Long): Flow<List<EvaluationItemEntity>>

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun upsertItem(i: EvaluationItemEntity): Long

  @Update suspend fun updateItem(i: EvaluationItemEntity)
}
