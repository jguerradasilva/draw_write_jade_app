package com.cadernoinfantil

import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Brush
import androidx.compose.material.icons.filled.Create
import androidx.compose.material.icons.filled.Save
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.PointerEventPass
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@Composable
fun HomeScreen(onDraw: () -> Unit, onWrite: () -> Unit) {
    Column(Modifier.fillMaxSize().background(Color(0xFFF2F8FF)).padding(WindowInsets.systemBars.asPaddingValues()).padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
        Text("Olá, Jade!", style = MaterialTheme.typography.headlineMedium, color = Color(0xFF1643A5))
        Text("O que vamos criar hoje?", style = MaterialTheme.typography.titleMedium, color = Color(0xFF34425A))
        Spacer(Modifier.height(20.dp))
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterHorizontally)) {
            HomeChoice("Desenhar", Icons.Default.Brush, Color(0xFF60A5FA), onDraw)
            HomeChoice("Escrever", Icons.Default.Create, Color(0xFFF59E0B), onWrite)
        }
    }
}

@Composable private fun HomeChoice(label: String, icon: androidx.compose.ui.graphics.vector.ImageVector, color: Color, action: () -> Unit) {
    Button(onClick = action, modifier = Modifier.widthIn(min = 140.dp, max = 220.dp).heightIn(min = 110.dp, max = 160.dp), shape = RoundedCornerShape(28.dp), colors = ButtonDefaults.buttonColors(containerColor = color, contentColor = Color(0xFF17243A))) {
        Column(Modifier.padding(12.dp), horizontalAlignment = Alignment.CenterHorizontally) { Icon(icon, null, Modifier.size(48.dp)); Spacer(Modifier.height(8.dp)); Text(label, fontSize = 24.sp) }
    }
}

@Composable
fun DrawScreen(onBack: () -> Unit) {
    val context = LocalContext.current
    val storage = remember { NotebookStorage(context) }
    val scope = rememberCoroutineScope()
    var selected by rememberSaveable { mutableIntStateOf(0) }
    var strokes by remember { mutableStateOf(emptyList<InkStroke>()) }
    var currentPoints by remember { mutableStateOf(emptyList<Offset>()) }
    var canvasSize by remember { mutableStateOf(IntSize.Zero) }
    var confirmNew by remember { mutableStateOf(false) }
    var saving by remember { mutableStateOf(false) }
    fun clear() { strokes = emptyList(); currentPoints = emptyList() }
    val saveDrawing = rememberLauncherForActivityResult(ActivityResultContracts.CreateDocument("image/png")) { uri ->
        if (uri != null) {
            val drawing = strokes.toList()
            val size = canvasSize
            saving = true
            scope.launch {
                val result = withContext(Dispatchers.IO) { storage.saveDrawing(uri, drawing, size.width, size.height) }
                saving = false
                Toast.makeText(context, if (result.isSuccess) "Desenho salvo!" else "Não foi possível salvar. Tente novamente.", Toast.LENGTH_LONG).show()
                if (result.isSuccess && strokes == drawing) clear()
            }
        }
    }
    fun saveAndClear() {
        if (!saving) saveDrawing.launch("desenho.png")
    }
    if (confirmNew) ConfirmNew(
        onSave = { confirmNew = false; saveAndClear() },
        onDiscard = { clear(); confirmNew = false },
        onDismiss = { confirmNew = false }
    )
    EditorScaffold(selected, { selected = it }, onBack, onNew = { if (strokes.isEmpty()) clear() else confirmNew = true }, onSave = {
        if (strokes.isEmpty()) { Toast.makeText(context, "Faça um desenho primeiro", Toast.LENGTH_SHORT).show(); return@EditorScaffold }
        saveAndClear()
    }) {
        androidx.compose.foundation.Canvas(Modifier.fillMaxSize().background(Color.White).border(1.dp, Color(0xFFE5E7EB)).semantics { contentDescription = "Área para desenhar" }.pointerInput(selected) {
            awaitEachGesture {
                val down = awaitFirstDown(requireUnconsumed = false)
                val points = mutableListOf(down.position)
                currentPoints = points.toList()
                while (true) {
                    val event = awaitPointerEvent(PointerEventPass.Main)
                    val change = event.changes.firstOrNull() ?: break
                    if (!change.pressed) break
                    points += change.position
                    currentPoints = points.toList()
                    change.consume()
                }
                if (points.isNotEmpty()) strokes = strokes + InkStroke(notebookPalette[selected].color, 8.dp.toPx(), points.toList())
                currentPoints = emptyList()
            }
        }) {
            canvasSize = IntSize(size.width.toInt(), size.height.toInt())
            fun paint(stroke: InkStroke) { drawPath(androidx.compose.ui.graphics.Path().also { p -> stroke.points.forEachIndexed { i, point -> if (i == 0) p.moveTo(point.x, point.y) else p.lineTo(point.x, point.y) } }, stroke.color, style = Stroke(stroke.width, cap = androidx.compose.ui.graphics.StrokeCap.Round, join = androidx.compose.ui.graphics.StrokeJoin.Round)) }
            strokes.forEach(::paint)
            if (currentPoints.isNotEmpty()) paint(InkStroke(notebookPalette[selected].color, 8.dp.toPx(), currentPoints))
        }
    }
}

@Composable
fun WriteScreen(onBack: () -> Unit) {
    val context = LocalContext.current
    val storage = remember { NotebookStorage(context) }
    val scope = rememberCoroutineScope()
    var selected by rememberSaveable { mutableIntStateOf(0) }
    var text by rememberSaveable { mutableStateOf("") }
    var confirmNew by remember { mutableStateOf(false) }
    fun saveAndClear() {
        scope.launch {
            val result = withContext(Dispatchers.IO) { storage.saveText(text, notebookPalette[selected]) }
            Toast.makeText(context, if (result.isSuccess) "Texto salvo!" else "Não foi possível salvar", Toast.LENGTH_SHORT).show()
            if (result.isSuccess) text = ""
        }
    }
    if (confirmNew) ConfirmNew(
        onSave = { confirmNew = false; saveAndClear() },
        onDiscard = { text = ""; confirmNew = false },
        onDismiss = { confirmNew = false }
    )
    EditorScaffold(selected, { selected = it }, onBack, onNew = { if (text.isBlank()) text = "" else confirmNew = true }, onSave = {
        if (text.isBlank()) { Toast.makeText(context, "Escreva algo primeiro", Toast.LENGTH_SHORT).show(); return@EditorScaffold }
        saveAndClear()
    }) {
        OutlinedTextField(value = text, onValueChange = { text = it }, modifier = Modifier.fillMaxSize().background(Color.White).padding(18.dp), textStyle = TextStyle(fontFamily = FontFamily.SansSerif, fontSize = 34.sp, color = notebookPalette[selected].color), placeholder = { Text("Escreva aqui...", fontSize = 34.sp) }, colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = Color.Transparent, unfocusedBorderColor = Color.Transparent))
    }
}

@Composable private fun EditorScaffold(selected: Int, onColor: (Int) -> Unit, onBack: () -> Unit, onNew: () -> Unit, onSave: () -> Unit, content: @Composable BoxScope.() -> Unit) {
    Column(Modifier.fillMaxSize().background(Color(0xFFF2F8FF)).padding(WindowInsets.systemBars.asPaddingValues())) {
        Row(Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()).heightIn(min = 76.dp).padding(horizontal = 12.dp), verticalAlignment = Alignment.CenterVertically) {
            FilledTonalIconButton(onClick = onBack, modifier = Modifier.size(58.dp)) { Icon(Icons.Default.ArrowBack, "Voltar") }
            Spacer(Modifier.width(14.dp)); ColorPalette(selected, onColor)
            Spacer(Modifier.width(14.dp)); FilledTonalButton(onClick = onNew, modifier = Modifier.height(54.dp)) { Icon(Icons.Default.Add, null); Spacer(Modifier.width(6.dp)); Text("Novo", fontSize = 18.sp) }
            Spacer(Modifier.width(10.dp)); Button(onClick = onSave, modifier = Modifier.height(54.dp)) { Icon(Icons.Default.Save, null); Spacer(Modifier.width(6.dp)); Text("Salvar", fontSize = 18.sp) }
        }
        Box(Modifier.weight(1f).fillMaxWidth(), content = content)
    }
}

@Composable private fun ColorPalette(selected: Int, onColor: (Int) -> Unit, modifier: Modifier = Modifier) {
    Row(modifier, horizontalArrangement = Arrangement.spacedBy(4.dp), verticalAlignment = Alignment.CenterVertically) {
        notebookPalette.forEachIndexed { index, entry ->
            Surface(
                onClick = { onColor(index) },
                modifier = Modifier.size(48.dp).semantics { contentDescription = "Cor ${entry.name}"; this.selected = selected == index }.padding(4.dp).border(if (selected == index) 4.dp else 1.dp, if (selected == index) Color.Black else Color.DarkGray, CircleShape),
                shape = CircleShape, color = entry.color, content = {}
            )
        }
    }
}

@Composable private fun ConfirmNew(onSave: () -> Unit, onDiscard: () -> Unit, onDismiss: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Começar outra página?") },
        text = { Text("Salve antes para não perder o que fez.") },
        confirmButton = {
            Button(onClick = onSave, colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF16A34A))) { Text("Salvar") }
        },
        dismissButton = {
            Button(onClick = onDiscard, colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFDC2626))) { Text("Não salvar") }
        }
    )
}
