package com.example.dsy1105_002d_vgrinen_bsanhueza.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.automirrored.outlined.Send
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.outlined.CameraAlt
import androidx.compose.material.icons.outlined.Check
import androidx.compose.material.icons.outlined.GppMaybe
import androidx.compose.material.icons.outlined.GpsFixed
import androidx.compose.material.icons.outlined.Phone
import androidx.compose.material.icons.outlined.Place
import androidx.compose.material.icons.outlined.ReportGmailerrorred
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material.icons.outlined.Timer
import androidx.compose.material.icons.outlined.TaskAlt
import androidx.compose.material.icons.outlined.Videocam
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material.icons.outlined.WarningAmber
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.dsy1105_002d_vgrinen_bsanhueza.model.AccionEvento
import com.example.dsy1105_002d_vgrinen_bsanhueza.model.EstadoAtencion
import com.example.dsy1105_002d_vgrinen_bsanhueza.model.Evento
import com.example.dsy1105_002d_vgrinen_bsanhueza.model.Prioridad
import com.example.dsy1105_002d_vgrinen_bsanhueza.model.UiState
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.BannerAviso
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.BotonCircular
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.BotonPrincipal
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.BotonSecundario
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.EstadoGuardian
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.IconoEnCaja
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.Pildora
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.PuntoEstado
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.Rotulo
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.TarjetaGuardian
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.TextoMono
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.TextoSecundarioTarjeta
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.theme.color
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.theme.paleta
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.theme.tenue
import com.example.dsy1105_002d_vgrinen_bsanhueza.viewmodel.DESCRIPCION_FALSA_ALARMA
import com.example.dsy1105_002d_vgrinen_bsanhueza.viewmodel.DetalleEventoViewModel
import kotlinx.coroutines.delay
import java.time.Duration
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import kotlin.math.abs

// Plazo del protocolo del mockup: confirmar en menos de 2 minutos
private const val PLAZO_SEGUNDOS = 120

// Pantalla "Alerta Crítica" del mockup (detalle de un evento o alerta).
// "usuario" es el usuario de la sesión: queda registrado en cada acción.
@Composable
fun DetalleEventoScreen(
    viewModel: DetalleEventoViewModel,
    eventoId: String,
    usuario: String,
    puedeRegistrarAcciones: Boolean,
    onVolver: () -> Unit,
    onReportarIncidencia: () -> Unit = {}
) {
    val estado by viewModel.estado.collectAsState()
    val enviando by viewModel.enviando.collectAsState()
    val errorAccion by viewModel.errorAccion.collectAsState()

    LaunchedEffect(eventoId) { viewModel.cargar(eventoId) }

    DetalleEventoContenido(
        estado = estado,
        enviando = enviando,
        errorAccion = errorAccion,
        puedeRegistrarAcciones = puedeRegistrarAcciones,
        onConfirmar = { viewModel.confirmarAlerta(usuario) },
        onFalsaAlarma = { viewModel.falsaAlarma(usuario) },
        onMarcarAtendido = { viewModel.marcarAtendido(usuario) },
        onReportarIncidencia = onReportarIncidencia,
        onDescartarError = viewModel::descartarErrorAccion,
        onReintentar = viewModel::reintentar,
        onVolver = onVolver
    )
}

// Sin ViewModel: solo dibuja el estado que recibe (se puede probar con Compose UI Test)
@Composable
fun DetalleEventoContenido(
    estado: UiState<Evento>,
    enviando: Boolean,
    errorAccion: String?,
    onConfirmar: () -> Unit,
    onFalsaAlarma: () -> Unit,
    onMarcarAtendido: () -> Unit,
    onDescartarError: () -> Unit,
    onReintentar: () -> Unit,
    onVolver: () -> Unit,
    onReportarIncidencia: () -> Unit = {},
    // false para el rol de seguimiento (Supervisor): ve la alerta y el historial, sin acciones
    puedeRegistrarAcciones: Boolean = true
) {
    val cargado = (estado as? UiState.Exito)?.datos
    val ahora = rememberSegundero()
    val colorAlerta = cargado?.prioridad?.color() ?: paleta.rojo

    Column(modifier = Modifier.fillMaxSize().background(paleta.fondo)) {
        // Encabezado: volver, "Alerta Crítica", "● CRÍTICO", "Hace 2 min" y la línea de color
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 14.dp)
        ) {
            BotonCircular(Icons.AutoMirrored.Outlined.ArrowBack, "Volver", onVolver, tamano = 40.dp)
            Text(
                text = cargado?.let { tituloAlerta(it.prioridad) } ?: "Detalle de alerta",
                color = paleta.texto,
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold,
                maxLines = 1,
                softWrap = false,
                overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f)
            )
            if (cargado != null) {
                Pildora(nivelAlerta(cargado.prioridad), colorAlerta, conPunto = true, mono = true,
                    relleno = colorAlerta, colorTexto = Color.White, colorPunto = Color(0xFF1F0A0A))
                TextoMono(haceCuanto(cargado.fechaHora, ahora), color = paleta.textoSecundario, tamano = 11.sp)
            }
        }
        Box(Modifier.fillMaxWidth(0.88f).height(3.dp).background(colorAlerta))

        EstadoGuardian(estado, onReintentar, Modifier.weight(1f)) { evento, _ ->
            ContenidoAlerta(
                evento = evento,
                enviando = enviando,
                errorAccion = errorAccion,
                puedeRegistrarAcciones = puedeRegistrarAcciones,
                onConfirmar = onConfirmar,
                onFalsaAlarma = onFalsaAlarma,
                onMarcarAtendido = onMarcarAtendido,
                onReportarIncidencia = onReportarIncidencia,
                onDescartarError = onDescartarError
            )
        }
    }
}

@Composable
private fun ContenidoAlerta(
    evento: Evento,
    enviando: Boolean,
    errorAccion: String?,
    puedeRegistrarAcciones: Boolean,
    onConfirmar: () -> Unit,
    onFalsaAlarma: () -> Unit,
    onMarcarAtendido: () -> Unit,
    onReportarIncidencia: () -> Unit,
    onDescartarError: () -> Unit
) {
    val color = evento.prioridad.color()
    val simulado = detalleSimulado(evento)
    val atendido = evento.estado == EstadoAtencion.ATENDIDA
    var aviso by rememberSaveable(evento.id) { mutableStateOf<String?>(null) }
    var llamando by rememberSaveable { mutableStateOf(false) }

    Column(
        verticalArrangement = Arrangement.spacedBy(16.dp),
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(18.dp)
    ) {
        // Falló un PUT o un POST: se informa aquí y el usuario puede repetir la acción
        if (errorAccion != null) {
            BannerAviso(errorAccion, onClick = onDescartarError, textoBoton = "Entendido")
        }

        // Tarjeta principal tintada
        TarjetaGuardian(fondo = color.tenue(0.08f), borde = color.tenue(0.55f), relleno = androidx.compose.foundation.layout.PaddingValues(20.dp)) {
            Row(horizontalArrangement = Arrangement.spacedBy(18.dp)) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(64.dp)
                        .background(color.tenue(0.15f), RoundedCornerShape(16.dp))
                        .border(1.dp, color.tenue(0.5f), RoundedCornerShape(16.dp))
                ) {
                    Icon(Icons.Outlined.WarningAmber, null, tint = color, modifier = Modifier.size(34.dp))
                }
                Column(verticalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.weight(1f)) {
                    Text(evento.titulo, color = paleta.texto, fontSize = 20.sp, fontWeight = FontWeight.SemiBold, lineHeight = 24.sp)
                    FilaDato(Icons.Outlined.Place, color) {
                        Text("${evento.camaraNombre} - ${evento.camaraId}", color = paleta.texto, fontSize = 15.sp)
                    }
                    FilaDato(Icons.Outlined.Schedule, paleta.textoSecundario) {
                        TextoMono(fechaCompleta(evento.fechaHora), tamano = 15.sp)
                    }
                    FilaDato(Icons.Outlined.Visibility, paleta.verde, fondo = true) {
                        Text(
                            buildAnnotatedString {
                                withStyle(SpanStyle(color = paleta.verde)) { append("Confianza IA: ") }
                                withStyle(SpanStyle(color = paleta.verde, fontWeight = FontWeight.Bold)) { append("${simulado.confianza}%") }
                                withStyle(SpanStyle(color = paleta.verde)) { append(" ${simulado.deteccion}") }
                            },
                            fontSize = 15.sp
                        )
                    }
                }
            }
            LinearProgressIndicator(
                progress = { simulado.confianza / 100f },
                color = paleta.verde,
                trackColor = paleta.fondo,
                strokeCap = StrokeCap.Round,
                modifier = Modifier.fillMaxWidth().padding(top = 20.dp).height(8.dp)
            )
        }

        // Video de 10 s y mapa del sector
        Row(horizontalArrangement = Arrangement.spacedBy(14.dp), modifier = Modifier.height(180.dp)) {
            TarjetaVideo(evento, Modifier.weight(1.3f)) { aviso = "Reproduciendo el clip de 10 s (simulado: no hay video real)." }
            MapaSector(evento, Modifier.weight(1f))
        }
        aviso?.let { TextoSecundarioTarjeta(it) }

        // Detalles del evento
        TarjetaGuardian(relleno = androidx.compose.foundation.layout.PaddingValues(horizontal = 18.dp, vertical = 16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(bottom = 8.dp)) {
                Icon(Icons.Outlined.ReportGmailerrorred, null, tint = paleta.textoSecundario, modifier = Modifier.size(20.dp))
                Rotulo("  Detalles del evento", tamano = 13.sp)
            }
            FilaDetalle(Icons.Outlined.GppMaybe, color, "Tipo", simulado.tipo)
            FilaDetalle(Icons.Outlined.Place, paleta.textoSecundario, "Zona", evento.ubicacionReferencial)
            FilaDetalle(Icons.Outlined.Videocam, paleta.textoSecundario, "Cámara", evento.camaraId.uppercase(), mono = true)
            FilaDetalle(Icons.Outlined.Timer, paleta.textoSecundario, "Duración", "${simulado.duracion} segundos")
            FilaDetalle(Icons.Outlined.TaskAlt, paleta.textoSecundario, "Estado", etiquetaEstado(evento))
        }

        // Acciones requeridas
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.width(4.dp).height(20.dp).background(paleta.rojo, RoundedCornerShape(2.dp)))
            Rotulo("  Acciones requeridas", tamano = 14.sp)
        }
        if (puedeRegistrarAcciones) {
            if (evento.estado == EstadoAtencion.EN_ATENCION) {
                BotonPrincipal(
                    texto = "Marcar como atendido",
                    onClick = onMarcarAtendido,
                    enabled = !enviando,
                    icono = Icons.Outlined.TaskAlt,
                    color = paleta.rojo,
                    modifier = Modifier.fillMaxWidth()
                )
            } else {
                BotonPrincipal(
                    texto = "Confirmar Alerta - Enviar a Central",
                    onClick = onConfirmar,
                    enabled = !enviando && !atendido,
                    icono = Icons.AutoMirrored.Outlined.Send,
                    color = paleta.rojo,
                    modifier = Modifier.fillMaxWidth()
                )
            }
            BotonSecundario(
                texto = "Falsa Alarma",
                onClick = onFalsaAlarma,
                enabled = !enviando && !atendido,
                icono = Icons.Outlined.Check,
                color = paleta.ambar,
                colorBorde = paleta.ambar.tenue(0.6f),
                fondo = paleta.ambar.tenue(0.08f),
                modifier = Modifier.fillMaxWidth()
            )
            if (enviando) {
                LinearProgressIndicator(color = paleta.azul, modifier = Modifier.fillMaxWidth())
            }
        } else {
            // Rol de seguimiento: sin acciones sobre la alerta
            TarjetaGuardian {
                TextoSecundarioTarjeta(
                    "Tu rol es de seguimiento: puedes revisar la alerta y su historial. " +
                        "Las acciones las registra un Operador."
                )
            }
        }
        BotonSecundario(
            texto = "Reportar Incidencia con foto",
            onClick = onReportarIncidencia,
            icono = Icons.Outlined.CameraAlt,
            modifier = Modifier.fillMaxWidth()
        )
        BotonSecundario(
            texto = "Llamar a Central",
            onClick = { llamando = true },
            icono = Icons.Outlined.Phone,
            modifier = Modifier.fillMaxWidth()
        )

        // Protocolo
        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .background(paleta.rojo.tenue(0.08f), RoundedCornerShape(18.dp))
                .border(1.dp, paleta.rojo.tenue(0.35f), RoundedCornerShape(18.dp))
                .padding(16.dp)
        ) {
            Icon(Icons.Outlined.WarningAmber, null, tint = paleta.rojo, modifier = Modifier.size(22.dp))
            Text(
                buildAnnotatedString {
                    withStyle(SpanStyle(color = paleta.rojo, fontWeight = FontWeight.SemiBold)) { append("Protocolo Insercode: ") }
                    withStyle(SpanStyle(color = paleta.textoSecundario)) {
                        append("Confirmar en menos de 2 minutos o se escala automáticamente a Central y Jefe de Seguridad.")
                    }
                },
                fontSize = 14.sp
            )
        }

        TiempoDeRespuesta(evento)

        // Historial de acciones (quién, qué y cuándo)
        Rotulo("Historial de acciones", tamano = 13.sp, modifier = Modifier.padding(top = 8.dp))
        TarjetaGuardian {
            evento.acciones.asReversed().forEach { accion ->
                TextoSecundarioTarjeta(lineaHistorial(accion), modifier = Modifier.padding(vertical = 3.dp))
            }
        }
    }

    if (llamando) {
        AlertDialog(
            onDismissRequest = { llamando = false },
            containerColor = paleta.superficie,
            titleContentColor = paleta.texto,
            textContentColor = paleta.textoSecundario,
            title = { Text("Llamar a Central") },
            text = { Text("Llamada simulada a la Central de monitoreo. En la versión final se marcará el número de la central del turno.") },
            confirmButton = { TextButton(onClick = { llamando = false }) { Text("Entendido", color = paleta.azulClaro) } }
        )
    }
}

@Composable
private fun FilaDato(icono: ImageVector, color: Color, fondo: Boolean = false, valor: @Composable () -> Unit) {
    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.size(32.dp).background(if (fondo) color.tenue(0.15f) else Color.Transparent, CircleShape)
        ) {
            Icon(icono, null, tint = color, modifier = Modifier.size(20.dp))
        }
        valor()
    }
}

@Composable
private fun FilaDetalle(icono: ImageVector, color: Color, rotulo: String, valor: String, mono: Boolean = false) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(14.dp),
        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp).semantics(mergeDescendants = true) {}
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.size(40.dp).background(paleta.fondo.copy(alpha = 0.6f), CircleShape).border(1.dp, paleta.borde, CircleShape)
        ) {
            Icon(icono, null, tint = color, modifier = Modifier.size(20.dp))
        }
        Text(rotulo, color = paleta.textoTenue, fontSize = 15.sp, modifier = Modifier.weight(1f))
        if (mono) TextoMono(valor, tamano = 15.sp) else Text(valor, color = paleta.texto, fontSize = 15.sp)
    }
}

// Tarjeta del clip: "● CAM-04 • REC", botón de reproducir, "Ver video de 10s" y formato
@Composable
private fun TarjetaVideo(evento: Evento, modifier: Modifier, onReproducir: () -> Unit) {
    Box(
        modifier = modifier
            .fillMaxHeight()
            .background(paleta.visor, RoundedCornerShape(20.dp))
            .border(1.dp, paleta.borde, RoundedCornerShape(20.dp))
            .clickable(role = Role.Button, onClick = onReproducir)
            .semantics(mergeDescendants = true) { contentDescription = "Ver video de 10 segundos, simulado" }
            .padding(12.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.align(Alignment.TopStart)) {
            PuntoEstado(paleta.rojo)
            TextoMono("  ${evento.camaraId.uppercase()} • REC", color = Color.White, tamano = 11.sp, peso = FontWeight.Bold)
        }
        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.align(Alignment.Center)) {
            Box(contentAlignment = Alignment.Center, modifier = Modifier.size(44.dp).background(Color.Black.copy(alpha = 0.7f), CircleShape)) {
                Icon(Icons.Filled.PlayArrow, null, tint = Color.White, modifier = Modifier.size(28.dp))
            }
            Text(
                "Ver video de 10s",
                color = Color.White,
                fontSize = 12.sp,
                modifier = Modifier.padding(top = 6.dp).background(Color.Black.copy(alpha = 0.6f), RoundedCornerShape(50)).padding(horizontal = 10.dp, vertical = 3.dp)
            )
        }
        TextoMono("00:10 • IR • 1080p", color = Color.White.copy(alpha = 0.7f), tamano = 10.sp, modifier = Modifier.align(Alignment.BottomStart))
        Icon(Icons.Outlined.Videocam, null, tint = Color.White.copy(alpha = 0.6f), modifier = Modifier.align(Alignment.BottomEnd).size(16.dp))
    }
}

// Mini mapa del sector: cuadrícula, perímetro punteado y la cámara marcada en rojo
@Composable
private fun MapaSector(evento: Evento, modifier: Modifier) {
    val rojo = paleta.rojo
    val linea = paleta.borde
    val tenueLinea = paleta.textoTenue
    Box(
        modifier = modifier
            .fillMaxHeight()
            .clip(RoundedCornerShape(20.dp))
            .background(paleta.superficie, RoundedCornerShape(20.dp))
            .border(1.dp, paleta.borde, RoundedCornerShape(20.dp))
            .semantics { contentDescription = "Mapa de ${evento.camaraNombre} con la cámara ${evento.camaraId}" }
    ) {
        Canvas(Modifier.fillMaxSize()) {
            val paso = size.width / 8
            var x = 0f
            while (x < size.width) { drawLine(linea.copy(alpha = 0.5f), Offset(x, 0f), Offset(x, size.height), 1f); x += paso }
            var y = 0f
            while (y < size.height) { drawLine(linea.copy(alpha = 0.5f), Offset(0f, y), Offset(size.width, y), 1f); y += paso }
            val punteado = PathEffect.dashPathEffect(floatArrayOf(10f, 8f))
            val m = size.width * 0.12f
            drawRect(tenueLinea, topLeft = Offset(m, size.height * 0.2f),
                size = androidx.compose.ui.geometry.Size(size.width - 2 * m, size.height * 0.62f),
                style = androidx.compose.ui.graphics.drawscope.Stroke(width = 2f, pathEffect = punteado))
            val esquinas = listOf(
                Offset(size.width * 0.25f, size.height * 0.34f), Offset(size.width * 0.75f, size.height * 0.34f),
                Offset(size.width * 0.28f, size.height * 0.72f), Offset(size.width * 0.72f, size.height * 0.72f)
            )
            esquinas.forEach { drawCircle(tenueLinea, 5f, it) }
            drawLine(tenueLinea, esquinas[0], esquinas[2], 2f); drawLine(tenueLinea, esquinas[1], esquinas[3], 2f)
            drawLine(tenueLinea, esquinas[2], esquinas[3], 2f)
            val marcador = Offset(size.width * 0.6f, size.height * 0.32f)
            drawCircle(rojo.copy(alpha = 0.25f), size.width * 0.12f, marcador)
            drawCircle(Color.White, size.width * 0.055f, marcador)
            drawCircle(rojo, size.width * 0.04f, marcador)
        }
        TextoMono("NORTE", color = paleta.textoTenue, tamano = 10.sp, modifier = Modifier.align(Alignment.TopCenter).padding(top = 8.dp))
        Text(
            evento.camaraId.uppercase(),
            color = Color.White,
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.align(Alignment.Center).padding(start = 30.dp, bottom = 10.dp)
                .background(paleta.rojo, RoundedCornerShape(6.dp)).padding(horizontal = 6.dp, vertical = 2.dp)
        )
        TextoMono(evento.camaraNombre.uppercase(), color = paleta.textoTenue, tamano = 9.sp,
            modifier = Modifier.align(Alignment.BottomStart).padding(8.dp))
        Icon(Icons.Outlined.GpsFixed, null, tint = paleta.textoTenue, modifier = Modifier.align(Alignment.BottomEnd).padding(8.dp).size(18.dp))
    }
}

// "TIEMPO DE RESPUESTA": cuenta 2 minutos desde que se abre la alerta (simulado)
@Composable
private fun TiempoDeRespuesta(evento: Evento) {
    var restante by rememberSaveable(evento.id) { mutableIntStateOf(PLAZO_SEGUNDOS) }
    val atendido = evento.estado == EstadoAtencion.ATENDIDA
    LaunchedEffect(evento.id, atendido) {
        while (!atendido && restante > 0) {
            delay(1000)
            restante--
        }
    }
    Column(verticalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.semantics(mergeDescendants = true) {}) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            PuntoEstado(if (atendido) paleta.verde else paleta.ambar, tamano = 10.dp)
            Rotulo("  Tiempo de respuesta", tamano = 13.sp, modifier = Modifier.weight(1f))
            TextoMono(
                when {
                    atendido -> "Atendida"
                    restante == 0 -> "Escalada"
                    else -> "%02d:%02d restante".format(restante / 60, restante % 60)
                },
                tamano = 17.sp,
                peso = FontWeight.Bold
            )
        }
        LinearProgressIndicator(
            progress = { if (atendido) 1f else restante / PLAZO_SEGUNDOS.toFloat() },
            color = if (atendido) paleta.verde else paleta.azul,
            trackColor = paleta.superficieAlta,
            strokeCap = StrokeCap.Round,
            modifier = Modifier.fillMaxWidth().height(8.dp)
        )
        Row {
            TextoMono("00:00", color = paleta.textoTenue, tamano = 11.sp, modifier = Modifier.weight(1f))
            TextoMono("02:00 AUTO-ESCALADO", color = paleta.textoTenue, tamano = 11.sp)
        }
    }
}

// Reloj de la pantalla ("Hace 2 min" se actualiza solo)
@Composable
private fun rememberSegundero(): LocalDateTime {
    var ahora by androidx.compose.runtime.remember { mutableStateOf(LocalDateTime.now()) }
    LaunchedEffect(Unit) {
        while (true) {
            delay(30_000)
            ahora = LocalDateTime.now()
        }
    }
    return ahora
}

// ---------- Textos derivados ----------

private fun tituloAlerta(p: Prioridad) = when (p) {
    Prioridad.CRITICA -> "Alerta Crítica"
    Prioridad.MEDIA -> "Alerta Media"
    Prioridad.BAJA -> "Evento"
}

private fun nivelAlerta(p: Prioridad) = when (p) {
    Prioridad.CRITICA -> "CRÍTICO"
    Prioridad.MEDIA -> "MEDIO"
    Prioridad.BAJA -> "BAJO"
}

private fun etiquetaEstado(e: Evento): String = when {
    e.acciones.any { it.descripcion == DESCRIPCION_FALSA_ALARMA } -> "Falsa alarma"
    else -> e.estado.etiqueta
}

private val FormatoFecha = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss")

private fun fechaCompleta(fechaHora: String): String =
    runCatching { LocalDateTime.parse(fechaHora).format(FormatoFecha) }.getOrDefault(fechaHora)

internal fun haceCuanto(fechaHora: String, ahora: LocalDateTime): String {
    val fecha = runCatching { LocalDateTime.parse(fechaHora) }.getOrNull() ?: return ""
    val minutos = Duration.between(fecha, ahora).toMinutes().coerceAtLeast(0)
    return when {
        minutos < 1 -> "Ahora"
        minutos < 60 -> "Hace $minutos min"
        else -> "Hace ${minutos / 60} h"
    }
}

// Datos que la API de prueba no trae (tipo, confianza de la IA, duración): se derivan del
// evento de forma fija, para que siempre se vean iguales. Son de demostración.
internal data class DetalleSimulado(val tipo: String, val deteccion: String, val confianza: Int, val duracion: Int)

internal fun detalleSimulado(e: Evento): DetalleSimulado {
    val h = abs(e.id.hashCode())
    val t = e.titulo.lowercase()
    val (tipo, deteccion) = when {
        "movimiento" in t || "persona" in t -> "Intrusión perimetral" to "persona detectada"
        "sin señal" in t -> "Falla de cámara" to "pérdida de señal"
        "puerta" in t -> "Acceso abierto" to "puerta abierta"
        "acceso" in t -> "Control de acceso" to "persona detectada"
        "objeto" in t -> "Objeto abandonado" to "objeto detectado"
        "vibración" in t || "reja" in t -> "Perímetro" to "vibración detectada"
        "iluminación" in t -> "Ambiental" to "cambio de luz"
        else -> "Evento de seguridad" to "evento detectado"
    }
    return DetalleSimulado(tipo, deteccion, confianza = 82 + h % 15, duracion = 6 + h % 20)
}

// "10:50 · operador@guardian.test · Tomó el evento" o "10:44 · Alerta generada por el sistema"
private fun lineaHistorial(accion: AccionEvento): String =
    if (accion.esDelSistema) "${accion.hora} · ${accion.descripcion}"
    else "${accion.hora} · ${accion.usuario} · ${accion.descripcion}"
