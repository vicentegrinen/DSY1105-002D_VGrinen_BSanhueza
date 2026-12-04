package com.example.dsy1105_002d_vgrinen_bsanhueza.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.Download
import androidx.compose.material.icons.outlined.ErrorOutline
import androidx.compose.material.icons.outlined.GppBad
import androidx.compose.material.icons.outlined.MeetingRoom
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.Tune
import androidx.compose.material.icons.outlined.Videocam
import androidx.compose.material.icons.outlined.VideocamOff
import androidx.compose.material.icons.outlined.WarningAmber
import androidx.compose.material.icons.outlined.WbIncandescent
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.dsy1105_002d_vgrinen_bsanhueza.model.EstadoAtencion
import com.example.dsy1105_002d_vgrinen_bsanhueza.model.Evento
import com.example.dsy1105_002d_vgrinen_bsanhueza.model.Prioridad
import com.example.dsy1105_002d_vgrinen_bsanhueza.model.UiState
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.BannerAviso
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.BarraSuperiorGuardian
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.BotonCircular
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.BotonPrincipal
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.ChipSeleccion
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.EstadoGuardian
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.EtiquetaTono
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.PuntoEstado
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.Rotulo
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.TarjetaGuardian
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.TextoMono
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.TextoSecundarioTarjeta
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.theme.color
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.theme.paleta
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.theme.tenue
import com.example.dsy1105_002d_vgrinen_bsanhueza.viewmodel.DESCRIPCION_FALSA_ALARMA
import com.example.dsy1105_002d_vgrinen_bsanhueza.viewmodel.EventosViewModel
import java.time.Duration
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime
import java.time.format.DateTimeFormatter
import java.util.Locale

// Turno del mockup (14:00 a 22:00): dato de demostración para el progreso del turno
private val INICIO_TURNO: LocalTime = LocalTime.of(14, 0)
private val FIN_TURNO: LocalTime = LocalTime.of(22, 0)

// Pestañas del historial del mockup
enum class PestanaHistorial(val etiqueta: String) { TODOS("Todos"), ALERTAS("Alertas"), EVENTOS("Eventos"), ACCESOS("Accesos") }

// Pantalla "Historial" del mockup: resumen del turno, pestañas, buscador, filtros,
// eventos agrupados por hora y "Exportar reporte de turno".
@Composable
fun EventosScreen(
    viewModel: EventosViewModel,
    onAbrirEvento: (String) -> Unit
) {
    val estado by viewModel.estado.collectAsState()

    // Se recarga al entrar: así refleja los cambios hechos en el detalle
    LaunchedEffect(Unit) { viewModel.cargar() }

    EventosContenido(estado = estado, onReintentar = viewModel::cargar, onAbrirEvento = onAbrirEvento)
}

// Sin ViewModel: solo dibuja el estado que recibe (se puede probar con Compose UI Test).
// "estado" trae todos los eventos; los filtros de esta pantalla se aplican aquí.
@Composable
fun EventosContenido(
    estado: UiState<List<Evento>>,
    onReintentar: () -> Unit,
    onAbrirEvento: (String) -> Unit
) {
    var pestana by rememberSaveable { mutableStateOf(PestanaHistorial.TODOS) }
    var busqueda by rememberSaveable { mutableStateOf("") }
    var ayer by rememberSaveable { mutableStateOf(false) }
    var camara01 by rememberSaveable { mutableStateOf(false) }
    var perimetro by rememberSaveable { mutableStateOf(false) }
    var criticas by rememberSaveable { mutableStateOf(false) }
    var mostrarFiltros by rememberSaveable { mutableStateOf(true) }
    var exportado by rememberSaveable { mutableStateOf(false) }
    val enfocarBusqueda = remember { FocusRequester() }
    val hoy = LocalDate.now()

    Column(modifier = Modifier.fillMaxSize().background(paleta.fondo)) {
        BarraSuperiorGuardian(
            titulo = "Historial",
            subtitulo = "Turno actual • ${hoy.format(DateTimeFormatter.ofPattern("dd MMM", Locale.forLanguageTag("es")))} • 14:00 - 22:00",
            puntoSubtitulo = paleta.verde
        ) {
            BotonCircular(Icons.Outlined.Search, "Buscar", { runCatching { enfocarBusqueda.requestFocus() } })
            BotonCircular(Icons.Outlined.Tune, if (mostrarFiltros) "Ocultar filtros" else "Mostrar filtros", { mostrarFiltros = !mostrarFiltros })
        }

        EstadoGuardian(estado, onReintentar, Modifier.weight(1f)) { todos, mensajeError ->
            val visibles = todos
                .filter { pestana == PestanaHistorial.TODOS || clasificar(it) == pestana }
                .filter { fechaDe(it)?.toLocalDate() == if (ayer) hoy.minusDays(1) else hoy }
                .filter { !camara01 || it.camaraId.equals("Cam-01", ignoreCase = true) }
                .filter { !perimetro || esPerimetro(it) }
                .filter { !criticas || it.prioridad == Prioridad.CRITICA }
                .filter { coincide(it, busqueda) }
            val grupos = visibles.groupBy { fechaDe(it)?.hour ?: 0 }.toSortedMap(compareByDescending { it })

            LazyColumn(
                contentPadding = PaddingValues(start = 18.dp, end = 18.dp, bottom = 18.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                if (mensajeError != null) item { BannerAviso(mensajeError, onClick = onReintentar) }
                item { ResumenTurno(todos.filter { fechaDe(it)?.toLocalDate() == hoy }) }
                item {
                    // Pestañas en una píldora
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                        modifier = Modifier
                            .horizontalScroll(rememberScrollState())
                            .background(paleta.superficie, RoundedCornerShape(50))
                            .border(1.dp, paleta.borde, RoundedCornerShape(50))
                            .padding(4.dp)
                    ) {
                        PestanaHistorial.entries.forEach { p ->
                            ChipSeleccion(p.etiqueta, p == pestana, { pestana = p })
                        }
                    }
                }
                item {
                    OutlinedTextField(
                        value = busqueda,
                        onValueChange = { busqueda = it },
                        placeholder = { Text("Buscar por cámara, zona o tipo...", color = paleta.textoTenue) },
                        leadingIcon = { Icon(Icons.Outlined.Search, contentDescription = null, tint = paleta.textoSecundario) },
                        singleLine = true,
                        shape = RoundedCornerShape(18.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = paleta.superficie,
                            unfocusedContainerColor = paleta.superficie,
                            unfocusedBorderColor = paleta.borde,
                            focusedBorderColor = paleta.azul
                        ),
                        modifier = Modifier.fillMaxWidth().focusRequester(enfocarBusqueda)
                    )
                }
                if (mostrarFiltros) {
                    item {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                            modifier = Modifier.horizontalScroll(rememberScrollState())
                        ) {
                            ChipSeleccion("Hoy", !ayer, { ayer = false }, conMarca = true)
                            ChipSeleccion("Ayer", ayer, { ayer = true }, conMarca = true)
                            ChipSeleccion("Cámara 01", camara01, { camara01 = !camara01 }, conMarca = true)
                            ChipSeleccion("Perímetro", perimetro, { perimetro = !perimetro }, conMarca = true)
                            ChipSeleccion("Críticas", criticas, { criticas = !criticas }, conMarca = true, punto = paleta.rojo)
                        }
                    }
                }
                if (visibles.isEmpty()) {
                    item { TextoSecundarioTarjeta("No hay eventos para este filtro.") }
                }
                grupos.forEach { (hora, eventos) ->
                    item(key = "hora-$hora") {
                        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(top = 8.dp)) {
                            Icon(Icons.Outlined.Schedule, null, tint = paleta.textoSecundario, modifier = Modifier.size(22.dp))
                            TextoMono("  %02d:00 - %02d:00".format(hora, (hora + 1) % 24), tamano = 16.sp, peso = FontWeight.Bold, modifier = Modifier.weight(1f))
                            TextoMono(if (eventos.size == 1) "1 evento" else "${eventos.size} eventos", color = paleta.textoTenue, tamano = 13.sp)
                        }
                    }
                    items(eventos, key = { it.id }) { evento ->
                        TarjetaHistorial(evento, onClick = { onAbrirEvento(evento.id) }, modifier = Modifier.padding(start = 22.dp))
                    }
                }
                item {
                    Rotulo(
                        "Fin del turno anterior",
                        color = paleta.textoTenue,
                        modifier = Modifier.fillMaxWidth().padding(top = 12.dp),
                    )
                }
                item {
                    BotonPrincipal(
                        texto = "Exportar reporte de turno  ·  PDF",
                        onClick = { exportado = true },
                        icono = Icons.Outlined.Download,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
                if (exportado) {
                    item {
                        TextoSecundarioTarjeta("Reporte de ${visibles.size} eventos preparado (simulado: aún no se genera el PDF).")
                    }
                }
            }
        }
    }
}

// Tarjeta de resumen: HOY, CRÍTICAS, PENDIENTE y el progreso del turno
@Composable
private fun ResumenTurno(deHoy: List<Evento>) {
    val ahora = LocalDateTime.now().toLocalTime()
    val totalMin = Duration.between(INICIO_TURNO, FIN_TURNO).toMinutes()
    val transcurrido = Duration.between(INICIO_TURNO, ahora).toMinutes().coerceIn(0, totalMin)
    val restante = totalMin - transcurrido
    val avance = (transcurrido * 100 / totalMin).toInt()

    TarjetaGuardian(fondo = paleta.superficie, relleno = PaddingValues(18.dp)) {
        Row(modifier = Modifier.height(IntrinsicSize.Min)) {
            CeldaResumen(Icons.Outlined.CalendarMonth, "Hoy", deHoy.size, "eventos registrados", paleta.textoSecundario, Modifier.weight(1f))
            Box(Modifier.width(1.dp).fillMaxHeight().background(paleta.borde))
            CeldaResumen(Icons.Outlined.WarningAmber, "Críticas", deHoy.count { it.prioridad == Prioridad.CRITICA }, "alertas críticas", paleta.rojo, Modifier.weight(1f))
            Box(Modifier.width(1.dp).fillMaxHeight().background(paleta.borde))
            CeldaResumen(Icons.Outlined.Schedule, "Pendiente", deHoy.count { it.estado == EstadoAtencion.PENDIENTE }, "requiere atención", paleta.ambar, Modifier.weight(1f))
        }
        Row(modifier = Modifier.padding(top = 18.dp, bottom = 8.dp)) {
            Rotulo("Progreso de turno", tamano = 12.sp, modifier = Modifier.weight(1f))
            TextoMono("$avance% • ${restante / 60}h ${restante % 60}m restantes", color = paleta.textoSecundario, tamano = 12.sp)
        }
        LinearProgressIndicator(
            progress = { avance / 100f },
            color = paleta.azul,
            trackColor = paleta.superficieAlta,
            strokeCap = StrokeCap.Round,
            modifier = Modifier.fillMaxWidth().height(8.dp)
        )
    }
}

@Composable
private fun CeldaResumen(icono: ImageVector, rotulo: String, valor: Int, detalle: String, color: Color, modifier: Modifier) {
    Column(modifier = modifier.padding(horizontal = 8.dp).semantics(mergeDescendants = true) {}) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(icono, null, tint = color, modifier = Modifier.size(18.dp))
            Rotulo(" $rotulo", color = color, tamano = 11.sp)
        }
        Text(valor.toString(), color = paleta.texto, fontSize = 26.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 4.dp))
        Text(detalle, color = if (color == paleta.textoSecundario) paleta.textoSecundario else color.tenue(0.85f), fontSize = 12.sp)
    }
}

// Tarjeta de un evento del historial (también la usa la pestaña Alertas):
// barra de color, ícono, título, lugar, hora, estado y miniatura de la cámara.
@Composable
internal fun TarjetaHistorial(evento: Evento, onClick: () -> Unit, modifier: Modifier = Modifier) {
    val color = if (clasificar(evento) == PestanaHistorial.ACCESOS) paleta.verde else evento.prioridad.color()
    val (estadoTexto, estadoColor) = estadoHistorial(evento)
    val pendienteCritica = evento.prioridad == Prioridad.CRITICA && evento.estado != EstadoAtencion.ATENDIDA
    val confirmada = evento.acciones.any { it.descripcion.startsWith("Confirmó la alerta") }

    TarjetaGuardian(modifier = modifier, onClick = onClick, relleno = PaddingValues(0.dp)) {
        Row(modifier = Modifier.height(IntrinsicSize.Min)) {
            Box(Modifier.width(4.dp).fillMaxHeight().background(color))
            Column(modifier = Modifier.padding(14.dp)) {
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier.size(46.dp).background(color.tenue(0.14f), RoundedCornerShape(14.dp))
                            .border(1.dp, color.tenue(0.4f), RoundedCornerShape(14.dp))
                    ) {
                        Icon(iconoHistorial(evento), null, tint = color, modifier = Modifier.size(24.dp))
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(evento.titulo, color = paleta.texto, fontSize = 16.sp, fontWeight = FontWeight.SemiBold,
                                maxLines = 2, overflow = TextOverflow.Ellipsis, modifier = Modifier.weight(1f, fill = false))
                            if (pendienteCritica) PuntoEstado(paleta.rojo, modifier = Modifier.padding(start = 6.dp))
                        }
                        Text(evento.camaraNombre, color = paleta.textoSecundario, fontSize = 14.sp)
                        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(top = 4.dp)) {
                            TextoMono(evento.hora, color = paleta.textoTenue, tamano = 12.sp)
                            Text("   ${evento.ubicacionReferencial}", color = paleta.textoTenue, fontSize = 12.sp,
                                maxLines = 1, overflow = TextOverflow.Ellipsis)
                        }
                    }
                    Column(horizontalAlignment = Alignment.End, verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        EtiquetaTono(estadoTexto, estadoColor)
                        MiniaturaCamara(evento.camaraId, if (evento.titulo.contains("sin señal", true)) paleta.rojo else paleta.verde)
                    }
                }
                if (confirmada && evento.prioridad == Prioridad.CRITICA) {
                    Box(Modifier.fillMaxWidth().padding(top = 10.dp).height(1.dp).background(paleta.rojo.tenue(0.4f)))
                    Rotulo("Confirmada • Evidencia guardada", color = paleta.rojo, tamano = 11.sp,
                        modifier = Modifier.fillMaxWidth().padding(top = 8.dp))
                }
            }
        }
    }
}

@Composable
private fun MiniaturaCamara(camaraId: String, punto: Color) {
    Box(
        modifier = Modifier.size(width = 64.dp, height = 40.dp)
            .background(paleta.visor, RoundedCornerShape(8.dp))
            .border(1.dp, paleta.borde, RoundedCornerShape(8.dp))
    ) {
        Icon(Icons.Outlined.Videocam, null, tint = Color.White.copy(alpha = 0.35f), modifier = Modifier.align(Alignment.TopCenter).padding(top = 4.dp).size(14.dp))
        TextoMono(camaraId.uppercase(), color = Color.White.copy(alpha = 0.7f), tamano = 8.sp,
            modifier = Modifier.align(Alignment.BottomStart).padding(start = 4.dp, bottom = 2.dp))
        PuntoEstado(punto, tamano = 5.dp, modifier = Modifier.align(Alignment.BottomEnd).padding(end = 5.dp, bottom = 5.dp))
    }
}

// ---------- Clasificación y textos ----------

internal fun clasificar(e: Evento): PestanaHistorial {
    val t = e.titulo.lowercase()
    return when {
        "acceso" in t || "puerta" in t -> PestanaHistorial.ACCESOS
        e.prioridad == Prioridad.BAJA -> PestanaHistorial.EVENTOS
        else -> PestanaHistorial.ALERTAS
    }
}

private fun esPerimetro(e: Evento): Boolean =
    listOf(e.camaraNombre, e.ubicacionReferencial, e.titulo).any { it.contains("perímetro", true) || it.contains("perimetral", true) }

private fun coincide(e: Evento, texto: String): Boolean {
    val t = texto.trim()
    if (t.isEmpty()) return true
    return listOf(e.titulo, e.camaraId, e.camaraNombre, e.ubicacionReferencial, clasificar(e).etiqueta)
        .any { it.contains(t, ignoreCase = true) }
}

private fun fechaDe(e: Evento): LocalDateTime? = runCatching { LocalDateTime.parse(e.fechaHora) }.getOrNull()

@Composable
private fun estadoHistorial(e: Evento): Pair<String, Color> = when {
    e.acciones.any { it.descripcion == DESCRIPCION_FALSA_ALARMA } -> "Falsa alarma" to paleta.textoSecundario
    e.estado == EstadoAtencion.ATENDIDA -> "Resuelto" to paleta.azulClaro
    e.estado == EstadoAtencion.EN_ATENCION -> "Confirmada" to paleta.verde
    else -> "Pendiente" to paleta.ambar
}

private fun iconoHistorial(e: Evento): ImageVector {
    val t = e.titulo.lowercase()
    return when {
        "sin señal" in t -> Icons.Outlined.VideocamOff
        "acceso" in t || "puerta" in t -> Icons.Outlined.MeetingRoom
        "iluminación" in t -> Icons.Outlined.WbIncandescent
        e.prioridad == Prioridad.CRITICA -> Icons.Outlined.GppBad
        e.prioridad == Prioridad.MEDIA -> Icons.Outlined.WarningAmber
        else -> Icons.Outlined.ErrorOutline
    }
}
