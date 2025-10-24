package com.tracao.avaliador.pdf

import android.content.Context
import android.graphics.Paint
import android.graphics.pdf.PdfDocument
import android.os.Environment
import com.tracao.avaliador.data.entity.EvaluationEntity
import com.tracao.avaliador.data.entity.EvaluationItemEntity
import java.io.File
import java.io.FileOutputStream
import java.util.Date

object PdfExporter {
  fun export(ctx: Context, evaluation: EvaluationEntity, items: List<EvaluationItemEntity>): File {
    val doc = PdfDocument()
    val paint = Paint()
    val title = Paint().apply { textSize = 18f; isFakeBoldText = true }

    val pageInfo = PdfDocument.PageInfo.Builder(595, 842, 1).create() // A4 72dpi
    val page = doc.startPage(pageInfo)
    val c = page.canvas

    var y = 40f
    c.drawText("Avaliação de Seminovo", 40f, y, title); y += 24
    c.drawText("Placa: ${evaluation.plate}  Modelo: ${evaluation.model}  Ano: ${evaluation.year}", 40f, y, paint); y += 20
    c.drawText("Data: ${Date.from(evaluation.createdAt)}", 40f, y, paint); y += 24

    c.drawText("Itens:", 40f, y, title); y += 18
    items.filter { it.selected }.forEach { itn ->
      val line = "- ${itn.name}  x${itn.qty} ${itn.unit}  @ R$ ${"%.2f".format(itn.unitCost)}  = R$ ${"%.2f".format(itn.qty * itn.unitCost)}"
      c.drawText(line, 40f, y, paint); y += 16
      itn.conditionNote?.let { note -> c.drawText("   Obs: $note", 40f, y, paint); y += 16 }
    }

    y += 12
    val total = items.filter { it.selected }.sumOf { it.qty * it.unitCost }
    c.drawText("TOTAL: R$ ${"%.2f".format(total)}", 40f, y, title)

    doc.finishPage(page)

    val outDir = File(ctx.getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS), "exports").apply { mkdirs() }
    val outFile = File(outDir, "avaliacao_${evaluation.plate}_${System.currentTimeMillis()}.pdf")
    FileOutputStream(outFile).use { doc.writeTo(it) }
    doc.close()
    return outFile
  }
}
