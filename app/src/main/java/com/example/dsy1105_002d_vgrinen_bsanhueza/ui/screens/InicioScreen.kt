package com.example.dsy1105_002d_vgrinen_bsanhueza.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Bolt
import androidx.compose.material.icons.outlined.MoreHoriz
import androidx.compose.material.icons.outlined.NotificationsNone
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material.icons.outlined.Shield
import androidx.compose.material.icons.outlined.Videocam
import androidx.compose.material.icons.outlined.WarningAmber
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.dsy1105_002d_vgrinen_bsanhueza.model.Camara
import com.example.dsy1105_002d_vgrinen_bsanhueza.model.EstadoAtencion
import com.example.dsy1105_002d_vgrinen_bsanhueza.model.Evento
import com.example.dsy1105_002d_vgrinen_bsanhueza.model.Prioridad
import com.example.dsy1105_002d_vgrinen_bsanhueza.model.UiState
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.BannerAviso
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.CargandoGuardian
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.EncabezadoSeccion
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.EtiquetaTono
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.IconoCirculo
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.Pildora
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.PuntoEstado
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.Rotulo
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.TarjetaCamaraMockup
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.TarjetaGuardian
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.TextoMono
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.TextoSecundarioTarjeta
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.ZONA_TURNO
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.rememberHoraActual
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.theme.color
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.theme.paleta
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.theme.tenue
import com.example.dsy1105_002d_vgrinen_bsanhueza.viewmodel.CamarasViewModel
import com.example.dsy1105_002d_vgrinen_bsanhueza.viewmodel.EventosViewModel

// Cuántas cámaras y eventos se muestran en Inicio (el resto está en sus pestañas)
private const val CAMARAS_EN_INICIO = 4
private const val EVENTOS_EN_INICIO = 4

// Pestaña "Inicio" del mockup: saludo y estado del turno, "Estado General",
// "Cámaras Asignadas", "Eventos en vivo", protocolo activo y "Reportar Incidencia".
// Usa los mismos datos simulados de la API que las pestañas Cámaras y Eventos.
@Composable
fun InicioScreen(
    camarasViewModel: CamarasViewModel,
    eventosViewModel: EventosViewModel,
    usuario: String,
    onAbrirCamara: (String) -> Unit,
    onVerCamaras: () -> Unit,
    onAbrirEvento: (String) -> Unit,
    onVerEventos: () -> Unit,
    onVerAlertas: () -> Unit,
    onReportarIncidencia: () -> Unit
) {
    val camaras by camarasViewModel.estado.collectAsState()
    val eventos by eventosViewModel.estado.collectAsState()

    LaunchedEffect(Unit) {
        camarasViewModel.cargar()
        eventosViewModel.cargar()
    }

    InicioContenido(
        camaras = camaras,
        eventos = eventos,
        usuario = usuario,
        onReintentar = {
            camarasViewModel.cargar()
            eventosViewModel.cargar()
        },
        onAbrirCamara = onAbrirCamara,
        onVerCamaras = onVerCamaras,
        onAbrirEvento = onAbrirEvento,
        onVerEventos = onVerEventos,
        onVerAlertas = onVerAlertas,
        onReportarIncidencia = onReportarIncidencia
    )
}

// Sin ViewModel: solo dibuja el estado que recibe
@Composable
fun InicioContenido(
    camaras: UiState<List<Camara>>,
    eventos: UiState<List<Evento>>,
    usuario: String,
    onReintentar: () -> Unit,
    onAbrirCamara: (String) -> Unit,
    onVerCamaras: () -> Unit,
    onAbrirEvento: (String) -> Unit,
    onVerEventos: () -> Unit,
    onVerAlertas: () -> Unit,
    onReportarIncidencia: () -> Unit
) {
    val hora = rememberHoraActual()
    val listaCamaras = datosDe(camaras)
    val listaEventos = datosDe(eventos)
    val alertas = listaEventos?.let { alertasActivas(it).size } ?: 0

    Box(modifier = Modifier.fillMaxSize().background(paleta.fondo)) {
        Column(
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 18.dp)
                .padding(top = 18.dp, bottom = 96.dp)
        ) {
            Saludo(usuario = usuario, alertas = alertas, onVerAlertas = onVerAlertas)

            val mensajeError = (camaras as? UiState.Error)?.mensaje ?: (eventos as? UiState.Error)?.mensaje
            if (mensajeError != null) BannerAviso(mensajeError, onClick = onReintentar)

            if (listaCamaras == null) {
                if (camaras is UiState.Cargando) CargandoGuardian(Modifier.padding(vertical = 24.dp))
            } else {
                EstadoGeneral(listaCamaras)

                EncabezadoSeccion("Cámaras Asignadas", accion = "Ver todas", onAccion = onVerCamaras)
                listaCamaras.take(CAMARAS_EN_INICIO).chunked(2).forEach { fila ->
                    Row(horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                        fila.forEach { camara ->
                            TarjetaCamaraMockup(
                                camara = camara,
                                hora = hora,
                                onClick = { onAbrirCamara(camara.id) },
                                modifier = Modifier.weight(1f)
                            )
                        }
                        if (fila.size == 1) Spacer(Modifier.weight(1f))
                    }
                }
            }

            EncabezadoSeccion("Eventos en vivo", extra = {
                PuntoEstado(paleta.rojo)
                Rotulo("  Live feed", color = paleta.textoSecundario)
            })
            when {
                listaEventos == null && eventos is UiState.Cargando -> CargandoGuardian(Modifier.padding(vertical = 24.dp))
                listaEventos.isNullOrEmpty() -> TextoSecundarioTarjeta("No hay eventos registrados.")
                else -> TarjetaGuardian(relleno = PaddingValues(0.dp)) {
                    listaEventos.take(EVENTOS_EN_INICIO).forEachIndexed { i, evento ->
                        if (i > 0) HorizontalDivider(color = paleta.borde)
                        FilaEventoEnVivo(evento, onClick = { onAbrirEvento(evento.id) })
                    }
                    HorizontalDivider(color = paleta.borde)
                    TextButton(onClick = onVerEventos, modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                        Text("Ver historial completo", color = paleta.textoSecundario, fontSize = 15.sp)
                    }
                }
            }

            // Tarjeta "Protocolo Activo"
            TarjetaGuardian {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                    IconoCirculo(Icons.Outlined.Shield, paleta.azulClaro)
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Protocolo Activo • Nivel 2", color = paleta.texto, fontSize = 15.sp, fontWeight = FontWeight.Medium)
                        Text("Encriptación E2E · Grabación continua habilitada", color = paleta.textoTenue, fontSize = 12.sp)
                    }
                    PuntoEstado(paleta.verde, tamano = 10.dp)
                }
            }
        }

        // Botón flotante "Reportar Incidencia"
        Surface(
            onClick = onReportarIncidencia,
            shape = RoundedCornerShape(50),
            color = paleta.azul,
            shadowElevation = 10.dp,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.padding(start = 10.dp, end = 26.dp, top = 10.dp, bottom = 10.dp)
            ) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier.size(38.dp).background(Color.White.tenue(0.18f), CircleShape)
                ) {
                    Icon(Icons.Outlined.WarningAmber, contentDescription = null, tint = Color.White, modifier = Modifier.size(22.dp))
                }
                Text("Reportar Incidencia", color = Color.White, fontSize = 17.sp, fontWeight = FontWeight.SemiBold)
            }
        }
    }
}

// Encabezado: avatar con iniciales, "Hola, …", turno, campana con contador y "EN LÍNEA"
@Composable
private fun Saludo(usuario: String, alertas: Int, onVerAlertas: () -> Unit) {
    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        Box {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(52.dp)
                    .border(2.dp, paleta.azul, CircleShape)
                    .padding(3.dp)
                    .background(paleta.superficie, CircleShape)
            ) {
                Text(inicialesDe(usuario), color = paleta.texto, fontWeight = FontWeight.Bold, fontSize = 16.sp)
            }
            Box(
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .size(16.dp)
                    .background(paleta.fondo, CircleShape)
                    .padding(2.dp)
                    .background(paleta.verde, CircleShape)
            )
        }
        Column(modifier = Modifier.weight(1f)) {
            Text(
                "Hola, ${nombreVisible(usuario)}",
                color = paleta.texto,
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.semantics { heading() }
            )
            Row(verticalAlignment = Alignment.CenterVertically) {
                PuntoEstado(paleta.verde, tamano = 6.dp)
                Text(" Turno Activo • $ZONA_TURNO", color = paleta.textoSecundario, fontSize = 13.sp,
                    maxLines = 1, softWrap = false, overflow = TextOverflow.Ellipsis)
            }
        }
        // Campana con el número de alertas activas: abre la pestaña Alertas
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(44.dp)
                .clickable(role = Role.Button, onClick = onVerAlertas)
                .semantics(mergeDescendants = true) { contentDescription = "Alertas, $alertas activas" }
        ) {
            Icon(Icons.Outlined.NotificationsNone, contentDescription = null, tint = paleta.textoSecundario, modifier = Modifier.size(26.dp))
            if (alertas > 0) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .offset(x = 2.dp, y = (-2).dp)
                        .size(20.dp)
                        .background(paleta.rojo, CircleShape)
                ) {
                    Text(alertas.toString(), color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
        Pildora("EN LÍNEA", paleta.verde, icono = Icons.Outlined.Shield)
    }
}

// Tarjeta "Estado General": total, activas, atención, capacidad operativa y sincronización
@Composable
private fun EstadoGeneral(camaras: List<Camara>) {
    val total = camaras.size
    val activas = camaras.count { it.enLinea }
    val atencion = total - activas
    val porcentaje = if (total == 0) 0 else activas * 100 / total

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                Brush.linearGradient(listOf(paleta.azul.tenue(0.35f), paleta.superficie)),
                RoundedCornerShape(24.dp)
            )
            .border(1.dp, paleta.azul.tenue(0.4f), RoundedCornerShape(24.dp))
            .padding(20.dp)
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("Estado General", color = paleta.texto, fontSize = 20.sp, fontWeight = FontWeight.SemiBold)
                    TextoMono("INSERCODE • GUARDIÁN OS V2.4", color = paleta.textoSecundario, tamano = 12.sp)
                }
                Icon(Icons.Outlined.MoreHoriz, contentDescription = null, tint = paleta.textoSecundario)
            }
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                CeldaEstado("Total", total, "Cámaras", Icons.Outlined.Videocam, paleta.textoSecundario, Modifier.weight(1f), tintada = false)
                CeldaEstado("Activas", activas, "En línea", null, paleta.verde, Modifier.weight(1f))
                CeldaEstado("Atención", atencion, "Sin señal", Icons.Outlined.Bolt, paleta.ambar, Modifier.weight(1f))
            }
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row {
                    TextoMono("CAPACIDAD OPERATIVA", color = paleta.textoSecundario, tamano = 12.sp, modifier = Modifier.weight(1f))
                    TextoMono("$porcentaje%", tamano = 13.sp, peso = FontWeight.Bold)
                }
                LinearProgressIndicator(
                    progress = { porcentaje / 100f },
                    color = paleta.azul,
                    trackColor = paleta.superficieAlta,
                    strokeCap = StrokeCap.Round,
                    modifier = Modifier.fillMaxWidth().height(8.dp)
                )
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Outlined.Schedule, null, tint = paleta.textoSecundario, modifier = Modifier.size(16.dp))
                    Text(" Última sincronización: recién", color = paleta.textoSecundario, fontSize = 12.sp, modifier = Modifier.weight(1f))
                    PuntoEstado(paleta.verde, tamano = 7.dp)
                    Text(" Sincronizado", color = paleta.verde, fontSize = 12.sp)
                }
            }
        }
    }
}

@Composable
private fun CeldaEstado(
    rotulo: String,
    valor: Int,
    detalle: String,
    icono: ImageVector?,
    color: Color,
    modifier: Modifier = Modifier,
    tintada: Boolean = true
) {
    Column(
        modifier = modifier
            .background(if (tintada) color.tenue(0.12f) else paleta.fondo.copy(alpha = 0.35f), RoundedCornerShape(16.dp))
            .border(1.dp, if (tintada) color.tenue(0.35f) else paleta.borde, RoundedCornerShape(16.dp))
            .semantics(mergeDescendants = true) {}
            .padding(12.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            if (icono != null) Icon(icono, null, tint = color, modifier = Modifier.size(16.dp))
            else PuntoEstado(color, tamano = 7.dp)
            Text(" ${rotulo.uppercase()}", color = color, fontSize = 11.sp, letterSpacing = 0.5.sp)
        }
        Text(valor.toString(), color = paleta.texto, fontSize = 26.sp, fontWeight = FontWeight.Bold)
        Text(detalle, color = if (tintada) color.tenue(0.8f) else paleta.textoSecundario, fontSize = 12.sp)
    }
}

// Fila de "Eventos en vivo": ícono en círculo, tipo, hora, título y lugar
@Composable
private fun FilaEventoEnVivo(evento: Evento, onClick: () -> Unit) {
    val (tipo, color) = tipoEnVivo(evento)
    Row(
        verticalAlignment = Alignment.Top,
        horizontalArrangement = Arrangement.spacedBy(14.dp),
        modifier = Modifier
            .fillMaxWidth()
            .clickable(role = Role.Button, onClick = onClick)
            .padding(16.dp)
    ) {
        IconoCirculo(iconoEnVivo(evento), color)
        Column(modifier = Modifier.weight(1f)) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                EtiquetaTono(tipo, color)
                TextoMono(evento.hora, color = paleta.textoSecundario)
            }
            Text(
                evento.titulo,
                color = paleta.texto,
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                modifier = Modifier.padding(top = 6.dp)
            )
            Text("${evento.camaraNombre} • ${evento.camaraId}", color = paleta.textoTenue, fontSize = 13.sp)
        }
        Icon(Icons.Outlined.MoreHoriz, contentDescription = null, tint = paleta.textoTenue)
    }
}

// Tipo del mockup: CRÍTICA (rojo), ALERTA (ámbar), EVENTO (verde si está atendido, azul si no)
@Composable
private fun tipoEnVivo(evento: Evento): Pair<String, Color> = when {
    evento.prioridad == Prioridad.CRITICA -> "CRÍTICA" to paleta.rojo
    evento.prioridad == Prioridad.MEDIA -> "ALERTA" to paleta.ambar
    evento.estado == EstadoAtencion.ATENDIDA -> "EVENTO" to paleta.verde
    else -> "EVENTO" to paleta.azulClaro
}

private fun iconoEnVivo(evento: Evento): ImageVector = when (evento.prioridad) {
    Prioridad.CRITICA -> Icons.Outlined.WarningAmber
    Prioridad.MEDIA -> Icons.Outlined.WarningAmber
    Prioridad.BAJA -> Icons.Outlined.Shield
}

// Datos que se pueden mostrar: los de éxito o los guardados que acompañan un error
internal fun <T> datosDe(estado: UiState<T>): T? = when (estado) {
    is UiState.Exito -> estado.datos
    is UiState.Error -> estado.datosGuardados
    is UiState.Cargando -> null
}

// "operador@guardian.test" -> "Operador"; "guardia-sur" -> "Guardia-sur"
internal fun nombreVisible(usuario: String): String =
    usuario.substringBefore('@').ifBlank { "Guardián" }.replaceFirstChar { it.uppercase() }

// Iniciales para el avatar: "operador@guardian.test" -> "OP", "guardia-sur" -> "GS"
internal fun inicialesDe(usuario: String): String {
    val nombre = usuario.substringBefore('@').ifBlank { return "GP" }
    val partes = nombre.split('-', '.', '_', ' ').filter { it.isNotBlank() }
    return if (partes.size >= 2) "${partes[0][0]}${partes[1][0]}".uppercase()
    else nombre.take(2).uppercase()
}
