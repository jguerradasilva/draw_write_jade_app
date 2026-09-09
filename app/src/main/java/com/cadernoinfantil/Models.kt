package com.cadernoinfantil

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.geometry.Offset

data class InkStroke(val color: Color, val width: Float, val points: List<Offset>)

data class NotebookColor(val name: String, val color: Color)

val notebookPalette = listOf(
    NotebookColor("Preto", Color(0xFF111111)),
    NotebookColor("Vermelho", Color(0xFFE53935)), NotebookColor("Amarelo", Color(0xFFFDD835)),
    NotebookColor("Azul", Color(0xFF1E88E5)), NotebookColor("Verde", Color(0xFF43A047)),
    NotebookColor("Laranja", Color(0xFFFB8C00)), NotebookColor("Roxo", Color(0xFF8E24AA)),
    NotebookColor("Vermelho-laranja", Color(0xFFF4511E)), NotebookColor("Amarelo-laranja", Color(0xFFFFB300)),
    NotebookColor("Amarelo-verde", Color(0xFFC0CA33)), NotebookColor("Azul-verde", Color(0xFF00897B)),
    NotebookColor("Azul-roxo", Color(0xFF5E35B1)), NotebookColor("Vermelho-roxo", Color(0xFFD81B60))
)

object FileNames {
    fun next(existing: Collection<String>, prefix: String, extension: String): String {
        val expression = Regex("^${Regex.escape(prefix)}_(\\d+)\\.${Regex.escape(extension)}$")
        val highest = existing.mapNotNull { expression.matchEntire(it)?.groupValues?.get(1)?.toIntOrNull() }.maxOrNull() ?: 0
        return "%s_%03d.%s".format(prefix, highest + 1, extension)
    }
}
