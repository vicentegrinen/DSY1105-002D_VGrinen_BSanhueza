package com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.theme.paleta
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.theme.tenue

// Una pestaña de la barra inferior: ruta, texto, ícono y un contador opcional (Alertas)
data class PestanaGuardian(
    val ruta: String,
    val etiqueta: String,
    val icono: ImageVector,
    val insignia: Int = 0
)

// Barra inferior del mockup: íconos de línea; la pestaña activa va en azul,
// con el ícono sobre un cuadrado tenue y un punto bajo el texto.
@Composable
fun BarraInferiorGuardian(
    pestanas: List<PestanaGuardian>,
    rutaSeleccionada: String,
    onSeleccionar: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.background(paleta.fondoElevado)) {
        HorizontalDivider(color = paleta.borde)
        Row(
            horizontalArrangement = Arrangement.SpaceAround,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp, bottom = 6.dp)
        ) {
            pestanas.forEach { pestana ->
                ItemBarra(
                    pestana = pestana,
                    seleccionada = pestana.ruta == rutaSeleccionada,
                    onClick = { onSeleccionar(pestana.ruta) },
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@Composable
private fun ItemBarra(
    pestana: PestanaGuardian,
    seleccionada: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val color = if (seleccionada) paleta.azulClaro else paleta.textoSecundario
    val descripcion = if (pestana.insignia > 0) "${pestana.etiqueta}, ${pestana.insignia} pendientes"
    else pestana.etiqueta
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .selectable(selected = seleccionada, role = Role.Tab, onClick = onClick)
            .semantics(mergeDescendants = true) { contentDescription = descripcion }
            .padding(vertical = 2.dp)
    ) {
        Box {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(width = 48.dp, height = 36.dp)
                    .background(
                        if (seleccionada) paleta.azul.tenue(0.16f) else Color.Transparent,
                        RoundedCornerShape(12.dp)
                    )
            ) {
                Icon(pestana.icono, contentDescription = null, tint = color, modifier = Modifier.size(24.dp))
            }
            if (pestana.insignia > 0) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .offset(x = 2.dp, y = (-4).dp)
                        .size(18.dp)
                        .background(paleta.rojo, CircleShape)
                ) {
                    Text(
                        text = if (pestana.insignia > 9) "9+" else pestana.insignia.toString(),
                        color = Color.White,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
        Text(
            text = pestana.etiqueta,
            color = color,
            fontSize = 12.sp,
            fontWeight = if (seleccionada) FontWeight.SemiBold else FontWeight.Normal,
            modifier = Modifier.padding(top = 4.dp)
        )
        Box(
            modifier = Modifier
                .padding(top = 3.dp)
                .size(4.dp)
                .background(if (seleccionada) paleta.azulClaro else Color.Transparent, CircleShape)
        )
        Box(Modifier.height(2.dp))
    }
}
