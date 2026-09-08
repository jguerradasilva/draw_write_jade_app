package com.cadernoinfantil

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.Path
import androidx.compose.ui.graphics.toArgb
import java.io.File
import java.io.FileOutputStream

class NotebookStorage(private val context: Context) {
    private fun folder(type: String): File = File(context.getExternalFilesDir(null), "CadernoInfantil/$type").apply { mkdirs() }

    fun saveDrawing(strokes: List<InkStroke>, width: Int, height: Int): Result<File> = runCatching {
        require(width > 0 && height > 0)
        val directory = folder("Desenhos")
        val target = File(directory, FileNames.next(directory.list().orEmpty().asList(), "desenho", "png"))
        val bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888)
        Canvas(bitmap).apply {
            drawColor(android.graphics.Color.WHITE)
            strokes.forEach { stroke ->
                val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = stroke.color.toArgb(); strokeWidth = stroke.width; style = Paint.Style.STROKE; strokeCap = Paint.Cap.ROUND; strokeJoin = Paint.Join.ROUND }
                val path = Path()
                stroke.points.forEachIndexed { index, point -> if (index == 0) path.moveTo(point.x, point.y) else path.lineTo(point.x, point.y) }
                drawPath(path, paint)
            }
        }
        FileOutputStream(target).use { bitmap.compress(Bitmap.CompressFormat.PNG, 100, it) }
        bitmap.recycle()
        target
    }

    fun saveText(text: String, color: NotebookColor): Result<File> = runCatching {
        val directory = folder("Textos")
        val target = File(directory, FileNames.next(directory.list().orEmpty().asList(), "texto", "txt"))
        target.writeText(text)
        File(target.parentFile, "${target.nameWithoutExtension}.color").writeText("${color.name}|${color.color.value}")
        target
    }
}
