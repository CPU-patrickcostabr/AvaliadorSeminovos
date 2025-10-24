package com.tracao.avaliador.data.entity

import androidx.room.*

@Entity(
  tableName = "evaluation_items",
  foreignKeys = [
    ForeignKey(entity = EvaluationEntity::class, parentColumns = ["id"], childColumns = ["evaluationId"], onDelete = ForeignKey.CASCADE),
    ForeignKey(entity = ItemEntity::class, parentColumns = ["id"], childColumns = ["itemId"], onDelete = ForeignKey.SET_NULL)
  ],
  indices = [Index("evaluationId"), Index("itemId")]
)
data class EvaluationItemEntity(
  @PrimaryKey(autoGenerate = true) val id: Long = 0,
  val evaluationId: Long,
  val itemId: Long?,
  val name: String,
  val qty: Double,
  val unit: String,
  val unitCost: Double,
  val supplierId: Long? = null,
  val conditionNote: String? = null,
  val selected: Boolean = true,
) {
  val subtotal: Double get() = qty * unitCost
}
