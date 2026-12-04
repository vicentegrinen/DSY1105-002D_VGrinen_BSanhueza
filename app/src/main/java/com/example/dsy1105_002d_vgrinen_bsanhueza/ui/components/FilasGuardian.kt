package com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.theme.paleta

// Ícono dentro de un cuadrado redondeado (filas de Perfil y estado del dispositivo)
@Composable
fun IconoEnCaja(
    icono: ImageVector,
    modifier: Modifier = Modifier,
    fondo: Color = paleta.superficieAlta,
    tinte: Color = paleta.texto,
    tamano: Dp = 44.dp
) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .size(tamano)
            .background(fondo, RoundedCornerShape(14.dp))
    ) {
        Icon(icono, contentDescription = null, tint = tinte, modifier = Modifier.size(tamano * 0.5f))
    }
}

// Fila de opción del mockup (Perfil): ícono en caja, título, subtítulo opcional y a la
// derecha una etiqueta, un interruptor o la flecha de "abrir".
@Composable
fun FilaOpcion(
    icono: ImageVector,
    titulo: String,
    modifier: Modifier = Modifier,
    subtitulo: String? = null,
    etiqueta: String? = null,
    onClick: (() -> Unit)? = null,
    interruptor: Boolean? = null,
    onInterruptor: ((Boolean) -> Unit)? = null
) {
    val accion: Modifier = when {
        interruptor != null && onInterruptor != null ->
            Modifier.clickable(role = Role.Switch) { onInterruptor(!interruptor) }
        onClick != null -> Modifier.clickable(role = Role.Button, onClick = onClick)
        else -> Modifier
    }
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(14.dp),
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = 72.dp)
            .then(accion)
            .semantics(mergeDescendants = true) {}
            .padding(horizontal = 16.dp, vertical = 10.dp)
    ) {
        IconoEnCaja(icono)
        Column(modifier = Modifier.weight(1f)) {
            Text(titulo, fontSize = 16.sp, fontWeight = FontWeight.Medium, color = paleta.texto)
            if (subtitulo != null) {
                Text(subtitulo, fontSize = 13.sp, color = paleta.textoSecundario)
            }
        }
        if (etiqueta != null) EtiquetaTono(etiqueta, paleta.azulClaro)
        if (interruptor != null) {
            // La fila completa responde al toque: el interruptor solo muestra el estado
            Switch(
                checked = interruptor,
                onCheckedChange = null,
                colors = SwitchDefaults.colors(
                    checkedTrackColor = paleta.azul,
                    checkedThumbColor = Color(0xFF0B1220),
                    uncheckedTrackColor = paleta.superficieAlta,
                    uncheckedThumbColor = paleta.textoSecundario,
                    uncheckedBorderColor = paleta.borde
                )
            )
        } else if (onClick != null) {
            Icon(
                Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = null,
                tint = paleta.textoSecundario
            )
        }
    }
}

// Separador fino entre filas de una misma tarjeta
@Composable
fun SeparadorFilas() {
    HorizontalDivider(color = paleta.borde)
}

// Indicador compacto: valor grande y etiqueta
@Composable
fun IndicadorCompacto(
    valor: String,
    etiqueta: String,
    modifier: Modifier = Modifier,
    colorValor: Color = paleta.texto
) {
    TarjetaGuardian(modifier = modifier.semantics(mergeDescendants = true) {}) {
        Text(valor, fontSize = 24.sp, fontWeight = FontWeight.Bold, color = colorValor)
        TextoSecundarioTarjeta(etiqueta)
    }
}

// Encabezado de sección con una acción a la derecha ("Cámaras Asignadas · Ver todas")
@Composable
fun EncabezadoSeccion(
    titulo: String,
    modifier: Modifier = Modifier,
    accion: String? = null,
    onAccion: (() -> Unit)? = null,
    extra: @Composable (() -> Unit)? = null
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier.fillMaxWidth()
    ) {
        TituloSeccion(titulo, modifier = Modifier.weight(1f))
        extra?.invoke()
        if (accion != null && onAccion != null) {
            Text(
                text = accion,
                fontSize = 15.sp,
                fontWeight = FontWeight.Medium,
                color = paleta.azulClaro,
                modifier = Modifier
                    .clickable(role = Role.Button, onClick = onAccion)
                    .padding(horizontal = 4.dp, vertical = 12.dp)
            )
        }
    }
}
