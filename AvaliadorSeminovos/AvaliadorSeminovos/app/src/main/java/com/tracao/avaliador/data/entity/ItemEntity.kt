package com.tracao.avaliador.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "items")
data class ItemEntity(
  @PrimaryKey(autoGenerate = true) val id: Long = 0,
  val name: String,
  val defaultQty: Double = 1.0,
  val defaultCost: Double = 0.0,
  val unit: String = "un",
  val supplierId: Long? = null,
  val active: Boolean = true
)
