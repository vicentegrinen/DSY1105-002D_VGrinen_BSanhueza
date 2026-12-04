package com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Sensors
import androidx.compose.material.icons.outlined.Videocam
import androidx.compose.material.icons.outlined.VideocamOff
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.dsy1105_002d_vgrinen_bsanhueza.model.Camara
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.theme.paleta
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.theme.tenue
import kotlinx.coroutines.delay
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

// Zona del turno del mockup ("Turno Activo • Zona Sur"): dato de demostración
const val ZONA_TURNO = "Zona Sur"

private val FormatoHora = DateTimeFormatter.ofPattern("HH:mm:ss")

// Hora actual que se actualiza cada segundo (relojes de las cámaras)
@Composable
fun rememberHoraActual(): LocalDateTime {
    var ahora by remember { mutableStateOf(LocalDateTime.now()) }
    LaunchedEffect(Unit) {
        while (true) {
            delay(1000)
            ahora = LocalDateTime.now()
        }
    }
    return ahora
}

fun horaConSegundos(fecha: LocalDateTime): String = fecha.format(FormatoHora)

// Vista previa simulada de una cámara (fondo oscuro, ícono y etiqueta de estado).
// "contenidoExtra" permite superponer textos (hora, códec, etc.).
@Composable
fun VistaCamara(
    enLinea: Boolean,
    modifier: Modifier = Modifier,
    tamanoIcono: Dp = 32.dp,
    descripcion: String = if (enLinea) "Vista simulada en vivo" else "Cámara sin señal",
    // Texto de la esquina; por defecto "EN VIVO" o "SIN SEÑAL" según el estado
    etiqueta: String = if (enLinea) "● EN VIVO" else "SIN SEÑAL",
    contenidoExtra: @Composable BoxScope.() -> Unit = {}
) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .background(paleta.visor, RoundedCornerShape(14.dp))
            .semantics { contentDescription = descripcion }
    ) {
        Icon(
            imageVector = if (enLinea) Icons.Outlined.Videocam else Icons.Outlined.VideocamOff,
            contentDescription = null,
            tint = Color.White.copy(alpha = 0.5f),
            modifier = Modifier.size(tamanoIcono)
        )
        EtiquetaVisor(
            texto = etiqueta,
            fondo = if (enLinea) paleta.rojo else Color(0xFF334155),
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(8.dp)
        )
        contenidoExtra()
    }
}

// Texto pequeño sobre el visor (monoespaciado, como el mockup)
@Composable
fun EtiquetaVisor(texto: String, fondo: Color, modifier: Modifier = Modifier) {
    Text(
        text = texto,
        color = Color.White,
        fontSize = 11.sp,
        fontWeight = FontWeight.Bold,
        fontFamily = FontFamily.Monospace,
        modifier = modifier
            .background(fondo, RoundedCornerShape(50))
            .padding(horizontal = 8.dp, vertical = 3.dp)
    )
}

// Tarjeta de cámara de "Cámaras Asignadas" (Inicio y pestaña Cámaras):
// REC u OFFLINE, "HD", ícono al centro, reloj, señal; abajo nombre, zona y estado.
@Composable
fun TarjetaCamaraMockup(
    camara: Camara,
    hora: LocalDateTime,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val enLinea = camara.enLinea
    TarjetaGuardian(
        modifier = modifier.semantics(mergeDescendants = true) {
            contentDescription = "${camara.nombre}, ${if (enLinea) "en línea" else "sin conexión"}"
        },
        onClick = onClick,
        relleno = androidx.compose.foundation.layout.PaddingValues(0.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(1.5f)
                .background(paleta.superficieAlta)
                .padding(10.dp)
        ) {
            if (enLinea) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(5.dp),
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .background(paleta.rojo, RoundedCornerShape(50))
                        .padding(horizontal = 9.dp, vertical = 4.dp)
                ) {
                    PuntoEstado(Color(0xFF450A0A), tamano = 7.dp)
                    Text("REC", color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                }
            } else {
                Text(
                    "OFFLINE",
                    color = paleta.textoSecundario,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.sp,
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(4.dp)
                )
            }
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .background(Color.Black.copy(alpha = 0.45f), RoundedCornerShape(50))
                    .padding(horizontal = 8.dp, vertical = 4.dp)
            ) {
                Icon(Icons.Outlined.Visibility, null, tint = Color.White, modifier = Modifier.size(13.dp))
                Text("HD", color = Color.White, fontSize = 10.sp)
            }
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .align(Alignment.Center)
                    .size(42.dp)
                    .background(paleta.superficie.copy(alpha = 0.6f), CircleShape)
                    .border(1.dp, paleta.borde, CircleShape)
            ) {
                Icon(
                    if (enLinea) Icons.Outlined.Videocam else Icons.Outlined.VideocamOff,
                    null,
                    tint = paleta.textoTenue,
                    modifier = Modifier.size(22.dp)
                )
            }
            TextoMono(
                texto = if (enLinea) horaConSegundos(hora) else "--:--:--",
                color = if (enLinea) Color.White else paleta.textoTenue,
                tamano = 12.sp,
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .background(Color.Black.copy(alpha = 0.55f), RoundedCornerShape(6.dp))
                    .padding(horizontal = 8.dp, vertical = 4.dp)
            )
            if (enLinea) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .size(26.dp)
                        .background(Color.Black.copy(alpha = 0.45f), CircleShape)
                ) {
                    Icon(Icons.Outlined.Sensors, null, tint = paleta.verde, modifier = Modifier.size(16.dp))
                }
            }
        }
        Column(modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp)) {
            Text(
                camara.nombre,
                color = paleta.texto,
                fontSize = 15.sp,
                fontWeight = FontWeight.Medium,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(top = 4.dp)) {
                Text(ZONA_TURNO, color = paleta.textoTenue, fontSize = 12.sp, modifier = Modifier.weight(1f))
                if (enLinea) {
                    PuntoEstado(paleta.verde, tamano = 6.dp)
                    Text(" En línea", color = paleta.verde, fontSize = 12.sp)
                } else {
                    Text("Sin conexión", color = paleta.textoTenue, fontSize = 12.sp)
                }
            }
        }
    }
}

// Visor de visión nocturna del detalle de cámara: verde con líneas de barrido,
// esquinas de encuadre y una puerta de fondo. Es un dibujo, no video real.
@Composable
fun VisorNocturno(modifier: Modifier = Modifier, contenido: @Composable BoxScope.() -> Unit = {}) {
    Box(modifier = modifier.semantics { contentDescription = "Vista nocturna simulada" }) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            drawRect(
                Brush.radialGradient(
                    listOf(Color(0xFF1B3A28), Color(0xFF0E2016), Color(0xFF07120C)),
                    center = Offset(size.width / 2, size.height / 2),
                    radius = size.maxDimension * 0.7f
                )
            )
            // Puerta al fondo
            val anchoPuerta = size.width * 0.28f
            val altoPuerta = size.height * 0.45f
            val izq = (size.width - anchoPuerta) / 2
            val arriba = size.height * 0.32f
            drawRect(
                Color(0xFF2A5A3C).copy(alpha = 0.55f),
                topLeft = Offset(izq, arriba),
                size = androidx.compose.ui.geometry.Size(anchoPuerta, altoPuerta)
            )
            drawRect(
                Color(0xFF0A1A10).copy(alpha = 0.8f),
                topLeft = Offset(izq, arriba + altoPuerta * 0.82f),
                size = androidx.compose.ui.geometry.Size(anchoPuerta, altoPuerta * 0.18f)
            )
            // Silueta
            drawCircle(Color(0xFF0B1A11), radius = anchoPuerta * 0.09f,
                center = Offset(izq + anchoPuerta * 0.62f, arriba + altoPuerta * 0.6f))
            drawRect(Color(0xFF0B1A11),
                topLeft = Offset(izq + anchoPuerta * 0.52f, arriba + altoPuerta * 0.66f),
                size = androidx.compose.ui.geometry.Size(anchoPuerta * 0.2f, altoPuerta * 0.3f))
            // Líneas de barrido
            var y = 0f
            while (y < size.height) {
                drawLine(Color.Black.copy(alpha = 0.18f), Offset(0f, y), Offset(size.width, y), 1f)
                y += 6f
            }
            // Esquinas de encuadre
            val m = 26.dp.toPx(); val l = 30.dp.toPx(); val g = 2.dp.toPx()
            val c = Color.White.copy(alpha = 0.55f)
            fun esquina(x: Float, yy: Float, dx: Float, dy: Float) {
                drawLine(c, Offset(x, yy), Offset(x + dx * l, yy), g)
                drawLine(c, Offset(x, yy), Offset(x, yy + dy * l), g)
            }
            esquina(m, m + 40.dp.toPx(), 1f, 1f)
            esquina(size.width - m, m + 40.dp.toPx(), -1f, 1f)
            esquina(m, size.height - m - 50.dp.toPx(), 1f, -1f)
            esquina(size.width - m, size.height - m - 50.dp.toPx(), -1f, -1f)
        }
        contenido()
    }
}
