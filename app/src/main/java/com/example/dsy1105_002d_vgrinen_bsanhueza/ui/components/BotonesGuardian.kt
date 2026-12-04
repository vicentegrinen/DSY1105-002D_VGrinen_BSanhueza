package com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.theme.paleta

// Botones del mockup: 56dp de alto y esquinas de 18dp.
private val FormaBoton = RoundedCornerShape(18.dp)
private val AltoMinimo = 56.dp

// Botón relleno (acción principal). "color" permite el rojo de "Confirmar alerta".
@Composable
fun BotonPrincipal(
    texto: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    icono: ImageVector? = null,
    iconoFinal: ImageVector? = null,
    color: Color = paleta.azul
) {
    Button(
        onClick = onClick,
        enabled = enabled,
        shape = FormaBoton,
        colors = ButtonDefaults.buttonColors(
            containerColor = color,
            contentColor = Color.White,
            disabledContainerColor = paleta.superficieAlta,
            disabledContentColor = paleta.textoTenue
        ),
        modifier = modifier.heightIn(min = AltoMinimo)
    ) {
        if (icono != null) {
            Icon(icono, contentDescription = null, modifier = Modifier.size(22.dp))
            Spacer(Modifier.width(10.dp))
        }
        Text(texto, fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
        if (iconoFinal != null) {
            Spacer(Modifier.width(12.dp))
            Icon(iconoFinal, contentDescription = null, modifier = Modifier.size(22.dp))
        }
    }
}

// Botón con borde (acción secundaria). "color" tiñe el texto y el borde
// (ámbar en "Falsa alarma", rojo en "Cerrar sesión").
@Composable
fun BotonSecundario(
    texto: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    icono: ImageVector? = null,
    color: Color = paleta.texto,
    colorBorde: Color = paleta.borde,
    fondo: Color = paleta.superficie
) {
    OutlinedButton(
        onClick = onClick,
        enabled = enabled,
        shape = FormaBoton,
        border = BorderStroke(1.dp, if (enabled) colorBorde else paleta.borde),
        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = fondo,
            contentColor = color,
            disabledContainerColor = fondo,
            disabledContentColor = paleta.textoTenue
        ),
        modifier = modifier.heightIn(min = AltoMinimo)
    ) {
        if (icono != null) {
            Icon(icono, contentDescription = null, modifier = Modifier.size(22.dp))
            Spacer(Modifier.width(10.dp))
        }
        Text(texto, fontSize = 16.sp, fontWeight = FontWeight.Medium)
    }
}
