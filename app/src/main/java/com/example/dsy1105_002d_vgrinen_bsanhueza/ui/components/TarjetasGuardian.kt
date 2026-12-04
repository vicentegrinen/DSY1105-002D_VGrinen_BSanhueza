package com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.ErrorOutline
import androidx.compose.material.icons.outlined.WarningAmber
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.dsy1105_002d_vgrinen_bsanhueza.model.Evento
import com.example.dsy1105_002d_vgrinen_bsanhueza.model.Prioridad
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.theme.color
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.theme.paleta
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.theme.tenue

val FormaTarjeta = RoundedCornerShape(20.dp)

// Tarjeta base del mockup: superficie azul marino, esquinas de 20dp y borde fino.
// Con onClick se vuelve presionable. "borde" y "fondo" permiten las tarjetas tintadas
// (por ejemplo, la alerta crítica en rojo).
@Composable
fun TarjetaGuardian(
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
    fondo: Color = paleta.superficie,
    borde: Color = paleta.borde,
    relleno: PaddingValues = PaddingValues(16.dp),
    contenido: @Composable ColumnScope.() -> Unit
) {
    val colores = CardDefaults.cardColors(containerColor = fondo, contentColor = paleta.texto)
    val trazo = BorderStroke(1.dp, borde)
    if (onClick != null) {
        Card(
            onClick = onClick,
            modifier = modifier.fillMaxWidth(),
            shape = FormaTarjeta,
            colors = colores,
            border = trazo
        ) {
            Column(modifier = Modifier.padding(relleno), content = contenido)
        }
    } else {
        Card(
            modifier = modifier.fillMaxWidth(),
            shape = FormaTarjeta,
            colors = colores,
            border = trazo
        ) {
            Column(modifier = Modifier.padding(relleno), content = contenido)
        }
    }
}

// Etiqueta redondeada de color con texto (prioridad, "En línea", "Sin señal")
@Composable
fun EtiquetaColor(
    texto: String,
    fondo: Color,
    colorTexto: Color,
    modifier: Modifier = Modifier
) {
    Text(
        text = texto,
        color = colorTexto,
        fontSize = 12.sp,
        fontWeight = FontWeight.SemiBold,
        modifier = modifier
            .background(fondo, RoundedCornerShape(50))
            .padding(horizontal = 10.dp, vertical = 3.dp)
    )
}

// Etiqueta de un color de la paleta sobre su versión tenue (estilo del mockup)
@Composable
fun EtiquetaTono(texto: String, color: Color, modifier: Modifier = Modifier) {
    EtiquetaColor(texto, color.tenue(0.16f), color, modifier)
}

// Prioridad con color y texto: crítica (rojo), media (ámbar), baja (verde)
@Composable
fun ChipPrioridad(prioridad: Prioridad, modifier: Modifier = Modifier) {
    EtiquetaTono(prioridad.etiqueta, prioridad.color(), modifier)
}

// Texto secundario pequeño de las tarjetas
@Composable
fun TextoSecundarioTarjeta(texto: String, modifier: Modifier = Modifier) {
    Text(
        text = texto,
        fontSize = 13.sp,
        color = paleta.textoSecundario,
        modifier = modifier
    )
}

// Título de una sección ("Cámaras Asignadas", "Eventos en vivo")
@Composable
fun TituloSeccion(texto: String, modifier: Modifier = Modifier) {
    Text(
        text = texto,
        fontSize = 18.sp,
        fontWeight = FontWeight.SemiBold,
        color = paleta.texto,
        modifier = modifier.semantics { heading() }
    )
}

// Ícono de cada prioridad en las listas
fun iconoDe(prioridad: Prioridad): ImageVector = when (prioridad) {
    Prioridad.CRITICA -> Icons.Outlined.ErrorOutline
    Prioridad.MEDIA -> Icons.Outlined.WarningAmber
    Prioridad.BAJA -> Icons.Outlined.CheckCircle
}

// Tarjeta de evento de las listas: ícono por prioridad, título, detalle, hora y prioridad
@Composable
fun TarjetaEvento(
    evento: Evento,
    detalle: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val color = evento.prioridad.color()
    TarjetaGuardian(modifier = modifier, onClick = onClick, relleno = PaddingValues(14.dp)) {
        Row(
            verticalAlignment = Alignment.Top,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            IconoCirculo(iconoDe(evento.prioridad), color)
            Column(modifier = Modifier.weight(1f)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    ChipPrioridad(evento.prioridad)
                    TextoMono(evento.hora, color = paleta.textoSecundario)
                }
                Text(
                    text = evento.titulo,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = paleta.texto,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.padding(top = 6.dp, bottom = 2.dp)
                )
                TextoSecundarioTarjeta(detalle)
            }
        }
    }
}
