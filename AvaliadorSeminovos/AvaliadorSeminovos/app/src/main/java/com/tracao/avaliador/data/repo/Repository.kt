package com.tracao.avaliador.data.repo

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import com.tracao.avaliador.data.dao.*
import com.tracao.avaliador.data.entity.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import java.io.File
import java.io.FileOutputStream
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class Repository @Inject constructor(
  private val itemDao: ItemDao,
  private val supplierDao: SupplierDao,
  private val evalDao: EvaluationDao,
  private val ctx: Context
) {
  fun items() = itemDao.observeActive()
  fun suppliers() = supplierDao.observeAll()
  fun evaluations() = evalDao.observeAll()
  fun evaluationItems(id: Long) = evalDao.observeItems(id)

  suspend fun saveItem(i: ItemEntity) = itemDao.upsert(i)
  suspend fun saveSupplier(s: SupplierEntity) = supplierDao.upsert(s)

  suspend fun newEvaluation(plate: String, model: String, year: Int, withPhotos: Boolean): Long {
    val dir = if (withPhotos) File(ctx.filesDir, "photos/${System.currentTimeMillis()}").apply { mkdirs() }.absolutePath else null
    return evalDao.insert(EvaluationEntity(plate = plate, model = model, year = year, photosDir = dir))
  }

  suspend fun addEvaluationItem(evaluationId: Long, base: ItemEntity, qty: Double, conditionNote: String?, supplierId: Long?) =
    evalDao.upsertItem(
      EvaluationItemEntity(
        evaluationId = evaluationId,
        itemId = base.id,
        name = base.name,
        qty = qty,
        unit = base.unit,
        unitCost = base.defaultCost,
        supplierId = supplierId,
        conditionNote = conditionNote
      )
    )

  fun savePhoto(evaluationId: Long, bitmap: Bitmap): File {
    val e = runBlocking { evalDao.observeAll().first().first { it.id == evaluationId } }
    val dir = e.photosDir ?: File(ctx.filesDir, "photos/${e.id}").apply { mkdirs() }.absolutePath
    val out = File(dir, "img_${System.currentTimeMillis()}.jpg")
    FileOutputStream(out).use { bitmap.compress(Bitmap.CompressFormat.JPEG, 90, it) }
    return out
  }
}
