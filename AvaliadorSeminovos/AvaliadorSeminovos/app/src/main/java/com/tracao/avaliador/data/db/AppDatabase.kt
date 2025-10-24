package com.tracao.avaliador.data.db

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.tracao.avaliador.data.dao.*
import com.tracao.avaliador.data.entity.*

@Database(
  entities = [ItemEntity::class, SupplierEntity::class, EvaluationEntity::class, EvaluationItemEntity::class],
  version = 1
)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {
  abstract fun itemDao(): ItemDao
  abstract fun supplierDao(): SupplierDao
  abstract fun evaluationDao(): EvaluationDao
}
