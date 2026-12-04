package com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.theme.paleta

// Chip del mockup (píldora). Dos estilos:
// - relleno (pestañas Todos/Alertas/...): azul cuando está seleccionado;
// - con marca (filtros Hoy/Ayer/...): borde claro y ✓ cuando está seleccionado.
// "punto" agrega el punto de color de "● Críticas".
@Composable
fun ChipSeleccion(
    texto: String,
    seleccionado: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    conMarca: Boolean = false,
    punto: Color? = null
) {
    val fondo = when {
        seleccionado && !conMarca -> paleta.azul
        else -> Color.Transparent
    }
    val borde = when {
        seleccionado && conMarca -> paleta.texto
        seleccionado -> paleta.azul
        else -> paleta.borde
    }
    val colorTexto = when {
        seleccionado && !conMarca -> Color.White
        seleccionado -> paleta.texto
        else -> paleta.textoSecundario
    }
    Surface(
        selected = seleccionado,
        onClick = onClick,
        enabled = enabled,
        shape = RoundedCornerShape(50),
        color = fondo,
        contentColor = colorTexto,
        border = BorderStroke(1.dp, borde),
        // Deshabilitado: se ve atenuado para que se note que no responde
        modifier = modifier.alpha(if (enabled) 1f else 0.5f)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 9.dp)
        ) {
            if (punto != null) PuntoEstado(punto)
            Text(text = texto, fontSize = 14.sp, color = colorTexto)
            if (seleccionado && conMarca) {
                Icon(Icons.Filled.Check, contentDescription = null, modifier = Modifier.size(16.dp))
            }
        }
    }
}
