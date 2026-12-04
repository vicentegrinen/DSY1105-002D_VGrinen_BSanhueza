package com.example.dsy1105_002d_vgrinen_bsanhueza.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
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
import androidx.compose.material.icons.filled.Circle
import androidx.compose.material.icons.outlined.CameraAlt
import androidx.compose.material.icons.outlined.CenterFocusWeak
import androidx.compose.material.icons.outlined.Dns
import androidx.compose.material.icons.outlined.FlashlightOff
import androidx.compose.material.icons.outlined.FlashlightOn
import androidx.compose.material.icons.outlined.Fullscreen
import androidx.compose.material.icons.outlined.FullscreenExit
import androidx.compose.material.icons.outlined.Mic
import androidx.compose.material.icons.outlined.MicOff
import androidx.compose.material.icons.outlined.MonitorHeart
import androidx.compose.material.icons.outlined.MoreVert
import androidx.compose.material.icons.outlined.Stop
import androidx.compose.material.icons.outlined.Wifi
import androidx.compose.material.icons.outlined.WifiOff
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.dsy1105_002d_vgrinen_bsanhueza.model.Camara
import com.example.dsy1105_002d_vgrinen_bsanhueza.model.UiState
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.BannerAviso
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.BotonCircular
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.EstadoGuardian
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.EtiquetaVisor
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.IconoEnCaja
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.Pildora
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.PuntoEstado
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.Rotulo
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.TarjetaGuardian
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.TextoMono
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.TextoSecundarioTarjeta
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.VisorNocturno
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.rememberHoraActual
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.theme.paleta
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.theme.tenue
import com.example.dsy1105_002d_vgrinen_bsanhueza.viewmodel.CamarasViewModel
import kotlinx.coroutines.delay
import java.time.format.DateTimeFormatter

private val FormatoVisor = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss")

// Vista en vivo de una cámara (pantalla "Cámaras" del mockup): visor nocturno con hora,
// controles FOTO · GRABAR/PARAR · HABLAR · LUZ · FULL y "Estado del dispositivo".
// No hay video real: los controles cambian el estado de la pantalla y avisan qué harían.
@Composable
fun DetalleCamaraScreen(
    viewModel: CamarasViewModel,
    camaraId: String,
    onVolver: () -> Unit
) {
    val estado by viewModel.estado.collectAsState()

    // Si se entra directo (por ejemplo, desde Inicio) y aún no hay datos, se cargan
    LaunchedEffect(camaraId) {
        if (estado !is UiState.Exito) viewModel.cargar()
    }

    DetalleCamaraContenido(estado = estado, camaraId = camaraId, onReintentar = viewModel::cargar, onVolver = onVolver)
}

@Composable
fun DetalleCamaraContenido(
    estado: UiState<List<Camara>>,
    camaraId: String,
    onReintentar: () -> Unit,
    onVolver: () -> Unit
) {
    val camara = datosDe(estado)?.firstOrNull { it.id == camaraId }
    // Estado local de los controles (simulado: no se guarda en ninguna parte)
    var grabando by rememberSaveable(camaraId) { mutableStateOf(true) }

    Column(modifier = Modifier.fillMaxSize().background(paleta.fondo)) {
        // Encabezado: volver, nombre, "● EN VIVO • HD", "● REC" y menú
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp),
            modifier = Modifier.fillMaxWidth().padding(horizontal = 18.dp, vertical = 14.dp)
        ) {
            BotonCircular(Icons.AutoMirrored.Outlined.ArrowBack, "Volver", onVolver)
            Column(modifier = Modifier.weight(1f)) {
                Text(camara?.nombre ?: "Cámara", color = paleta.texto, fontSize = 22.sp, fontWeight = FontWeight.SemiBold)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    PuntoEstado(if (camara?.enLinea != false) paleta.rojo else paleta.textoTenue)
                    Rotulo(
                        if (camara?.enLinea != false) "  En vivo • HD" else "  Sin señal",
                        color = if (camara?.enLinea != false) paleta.rojo else paleta.textoTenue,
                        tamano = 13.sp
                    )
                }
            }
            if (camara?.enLinea == true && grabando) Pildora("REC", paleta.rojo, conPunto = true, mono = true)
            Icon(Icons.Outlined.MoreVert, contentDescription = null, tint = paleta.textoSecundario)
        }

        EstadoGuardian(estado, onReintentar, Modifier.weight(1f)) { _, mensajeError ->
            if (camara == null) {
                Column(modifier = Modifier.padding(18.dp)) {
                    TextoSecundarioTarjeta("No se encontró la cámara $camaraId.")
                }
            } else {
                ContenidoCamara(camara, mensajeError, onReintentar, grabando) { grabando = it }
            }
        }
    }
}

@Composable
private fun ContenidoCamara(
    camara: Camara,
    mensajeError: String?,
    onReintentar: () -> Unit,
    grabando: Boolean,
    onGrabando: (Boolean) -> Unit
) {
    var hablando by rememberSaveable(camara.id) { mutableStateOf(false) }
    var luz by rememberSaveable(camara.id) { mutableStateOf(false) }
    var pantallaCompleta by rememberSaveable(camara.id) { mutableStateOf(false) }
    var aviso by rememberSaveable(camara.id) { mutableStateOf<String?>(null) }
    val ahora = rememberHoraActual()
    // Tiempo de grabación: parte en 00:14:37 (como el mockup) y avanza mientras graba
    var segundosGrabacion by rememberSaveable(camara.id) { mutableLongStateOf(14 * 60 + 37L) }
    LaunchedEffect(grabando, camara.enLinea) {
        while (grabando && camara.enLinea) {
            delay(1000)
            segundosGrabacion++
        }
    }
    val activa = camara.enLinea

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        if (mensajeError != null) BannerAviso(mensajeError, onClick = onReintentar, modifier = Modifier.padding(18.dp))

        // Visor nocturno a todo el ancho
        VisorNocturno(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(if (pantallaCompleta) 0.62f else 0.78f)
        ) {
            if (activa) {
                Column(modifier = Modifier.align(Alignment.TopStart).padding(18.dp)) {
                    TextoMono(ahora.format(FormatoVisor), color = Color(0xFF6EE7A0), tamano = 15.sp)
                    TextoMono("INSERCODE ${camara.id.uppercase()}", color = Color(0xFF6EE7A0), tamano = 14.sp)
                }
                EtiquetaVisor(
                    texto = if (luz) "LUZ • ON" else "IR • AUTO",
                    fondo = Color.Black.copy(alpha = 0.6f),
                    modifier = Modifier.align(Alignment.TopEnd).padding(18.dp)
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.align(Alignment.BottomStart).padding(start = 22.dp, bottom = 78.dp)
                ) {
                    Icon(Icons.Outlined.CenterFocusWeak, null, tint = Color.White.copy(alpha = 0.6f), modifier = Modifier.size(20.dp))
                    TextoMono("  LIVE", color = Color.White.copy(alpha = 0.6f), tamano = 12.sp)
                }
            } else {
                Text(
                    "SIN SEÑAL · Última señal: ${camara.horaUltimaSenal ?: "sin registro"}",
                    color = Color.White,
                    fontSize = 13.sp,
                    modifier = Modifier.align(Alignment.Center).background(Color.Black.copy(alpha = 0.6f), RoundedCornerShape(8.dp)).padding(10.dp)
                )
            }
            // Franja inferior: REC y tiempo, códec y señal
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(10.dp)
                    .fillMaxWidth()
                    .background(Color.Black.copy(alpha = 0.7f), RoundedCornerShape(16.dp))
                    .padding(horizontal = 16.dp, vertical = 12.dp)
            ) {
                PuntoEstado(if (activa && grabando) paleta.rojo else paleta.textoTenue, tamano = 12.dp)
                TextoMono(
                    if (activa && grabando) "  • REC  ${duracion(segundosGrabacion)}" else "  PAUSA ${duracion(segundosGrabacion)}",
                    color = Color.White, tamano = 15.sp, peso = FontWeight.Bold,
                    modifier = Modifier.weight(1f)
                )
                TextoMono("H.265 • 25FPS  ", color = Color.White.copy(alpha = 0.6f), tamano = 12.sp)
                Icon(if (activa) Icons.Outlined.Wifi else Icons.Outlined.WifiOff, null, tint = if (activa) paleta.verde else paleta.textoTenue, modifier = Modifier.size(20.dp))
            }
        }

        // Controles
        Row(
            horizontalArrangement = Arrangement.SpaceEvenly,
            modifier = Modifier
                .fillMaxWidth()
                .background(paleta.fondoElevado)
                .padding(vertical = 20.dp)
        ) {
            BotonControl("Foto", Icons.Outlined.CameraAlt, enabled = activa) {
                aviso = "Captura guardada en la galería del turno (simulado)."
            }
            BotonControl(
                etiqueta = if (grabando) "Parar" else "Grabar",
                icono = if (grabando) Icons.Filled.Circle else Icons.Outlined.Stop,
                enabled = activa,
                activo = grabando,
                principal = true
            ) {
                onGrabando(!grabando)
                aviso = if (grabando) "Grabación detenida (simulado)." else "Grabación reanudada (simulado)."
            }
            BotonControl("Hablar", if (hablando) Icons.Outlined.Mic else Icons.Outlined.MicOff, enabled = activa, activo = hablando) {
                hablando = !hablando
                aviso = if (hablando) "Micrófono abierto hacia el parlante de la cámara (simulado)." else "Micrófono cerrado."
            }
            BotonControl("Luz", if (luz) Icons.Outlined.FlashlightOn else Icons.Outlined.FlashlightOff, enabled = activa, activo = luz) {
                luz = !luz
                aviso = if (luz) "Foco de la cámara encendido (simulado)." else "Foco apagado."
            }
            BotonControl("Full", if (pantallaCompleta) Icons.Outlined.FullscreenExit else Icons.Outlined.Fullscreen, activo = pantallaCompleta) {
                pantallaCompleta = !pantallaCompleta
            }
        }
        aviso?.let {
            TextoSecundarioTarjeta(it, modifier = Modifier.padding(horizontal = 22.dp, vertical = 8.dp))
        }

        // Estado del dispositivo
        TarjetaGuardian(modifier = Modifier.padding(18.dp), fondo = paleta.superficie) {
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(bottom = 16.dp)) {
                Rotulo("Estado del dispositivo", tamano = 13.sp, modifier = Modifier.weight(1f))
                PuntoEstado(if (activa) paleta.verde else paleta.rojo, tamano = 10.dp)
            }
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                CeldaDispositivo(Icons.Outlined.MonitorHeart, paleta.verde, "Estado", Modifier.weight(1f)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(if (activa) "En línea " else "Sin señal ", color = if (activa) paleta.verde else paleta.rojo, fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
                        PuntoEstado(if (activa) paleta.verde else paleta.rojo, tamano = 6.dp)
                    }
                }
                CeldaDispositivo(if (activa) Icons.Outlined.Wifi else Icons.Outlined.WifiOff, paleta.azulClaro, "Señal", Modifier.weight(1f)) {
                    Text(if (activa) "Excelente" else "Sin señal", color = paleta.texto, fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
                    BarrasSenal(if (activa) 4 else 0)
                }
                CeldaDispositivo(Icons.Outlined.Dns, paleta.morado, "Grabación", Modifier.weight(1f)) {
                    Text("Nube + Local", color = paleta.texto, fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
                }
            }
            if (camara.alertasPendientes > 0) {
                TextoSecundarioTarjeta(
                    if (camara.alertasPendientes == 1) "1 alerta pendiente en esta cámara"
                    else "${camara.alertasPendientes} alertas pendientes en esta cámara",
                    modifier = Modifier.padding(top = 14.dp)
                )
            }
        }
    }
}

// Botón redondo con su etiqueta en mayúsculas debajo (fila de controles)
@Composable
private fun BotonControl(
    etiqueta: String,
    icono: ImageVector,
    enabled: Boolean = true,
    activo: Boolean = false,
    principal: Boolean = false,
    onClick: () -> Unit
) {
    val fondo = when {
        principal && activo -> paleta.rojo
        activo -> paleta.azul
        else -> paleta.superficieAlta
    }
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Surface(
            onClick = onClick,
            enabled = enabled,
            shape = CircleShape,
            color = fondo,
            shadowElevation = if (principal && activo) 10.dp else 0.dp,
            modifier = Modifier
                .size(if (principal) 66.dp else 58.dp)
                .semantics {
                    contentDescription = etiqueta
                    role = Role.Button
                    stateDescription = if (activo) "Activado" else "Desactivado"
                }
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    icono,
                    contentDescription = null,
                    tint = if (!enabled) paleta.textoTenue else if (activo || principal) Color.White else paleta.texto,
                    modifier = Modifier.size(if (principal) 30.dp else 26.dp)
                )
            }
        }
        Rotulo(
            etiqueta,
            color = if (activo) paleta.texto else paleta.textoSecundario,
            tamano = 12.sp,
            // El botón ya anuncia la etiqueta: el texto visible no se lee dos veces
            modifier = Modifier.padding(top = 8.dp).clearAndSetSemantics { }
        )
    }
}

@Composable
private fun CeldaDispositivo(
    icono: ImageVector,
    color: Color,
    rotulo: String,
    modifier: Modifier = Modifier,
    valor: @Composable () -> Unit
) {
    Column(
        modifier = modifier
            .background(paleta.fondo.copy(alpha = 0.5f), RoundedCornerShape(16.dp))
            .border(1.dp, paleta.borde, RoundedCornerShape(16.dp))
            .semantics(mergeDescendants = true) {}
            .padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        IconoEnCaja(icono, fondo = color.tenue(0.15f), tinte = color, tamano = 40.dp)
        Rotulo(rotulo, tamano = 11.sp)
        valor()
    }
}

@Composable
private fun BarrasSenal(nivel: Int) {
    Row(verticalAlignment = Alignment.Bottom, horizontalArrangement = Arrangement.spacedBy(3.dp)) {
        (1..4).forEach { i ->
            Box(
                Modifier
                    .width(4.dp)
                    .height((6 + i * 3).dp)
                    .background(if (i <= nivel) paleta.azulClaro else paleta.borde, RoundedCornerShape(2.dp))
            )
        }
    }
}

// 877 -> "00:14:37"
private fun duracion(segundos: Long): String =
    "%02d:%02d:%02d".format(segundos / 3600, (segundos % 3600) / 60, segundos % 60)
