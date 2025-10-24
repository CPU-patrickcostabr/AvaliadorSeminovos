package com.tracao.avaliador.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.time.Instant

@Entity(tableName = "evaluations")
data class EvaluationEntity(
  @PrimaryKey(autoGenerate = true) val id: Long = 0,
  val plate: String,
  val model: String,
  val year: Int,
  val createdAt: Instant = Instant.now(),
  val photosDir: String? = null,
  val total: Double = 0.0
)
