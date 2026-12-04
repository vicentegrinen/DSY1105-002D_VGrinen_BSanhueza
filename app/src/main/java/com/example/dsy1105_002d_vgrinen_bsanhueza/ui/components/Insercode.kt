package com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Shield
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.theme.paleta
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.theme.tenue

// Piezas pequeñas del sistema visual del mockup (INSERCODE Design System).

// Rótulo en mayúsculas con letras espaciadas ("CORREO ELECTRÓNICO", "MI CUENTA")
@Composable
fun Rotulo(
    texto: String,
    modifier: Modifier = Modifier,
    color: Color = paleta.textoSecundario,
    tamano: TextUnit = 12.sp
) {
    Text(
        text = texto.uppercase(),
        color = color,
        fontSize = tamano,
        fontWeight = FontWeight.SemiBold,
        letterSpacing = 1.6.sp,
        modifier = modifier
    )
}

// Texto monoespaciado para horas, contadores e identificadores ("14:32:11", "CAM-04")
@Composable
fun TextoMono(
    texto: String,
    modifier: Modifier = Modifier,
    color: Color = paleta.texto,
    tamano: TextUnit = 13.sp,
    peso: FontWeight = FontWeight.Normal
) {
    Text(
        text = texto,
        color = color,
        fontSize = tamano,
        fontFamily = FontFamily.Monospace,
        fontWeight = peso,
        modifier = modifier
    )
}

// Punto de estado (verde "en línea", rojo "REC")
@Composable
fun PuntoEstado(color: Color, modifier: Modifier = Modifier, tamano: Dp = 8.dp) {
    Box(
        modifier = modifier
            .size(tamano)
            .background(color, CircleShape)
    )
}

// Píldora con borde: "● EN LÍNEA", "Acceso Seguro", "● REC"
@Composable
fun Pildora(
    texto: String,
    color: Color,
    modifier: Modifier = Modifier,
    icono: ImageVector? = null,
    conPunto: Boolean = false,
    relleno: Color = color.tenue(0.12f),
    colorTexto: Color = color,
    mono: Boolean = false,
    colorPunto: Color = color
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        modifier = modifier
            .background(relleno, RoundedCornerShape(50))
            .border(1.dp, color.tenue(0.45f), RoundedCornerShape(50))
            .padding(horizontal = if (mono) 10.dp else 12.dp, vertical = 6.dp)
    ) {
        if (conPunto) PuntoEstado(colorPunto, tamano = 7.dp)
        if (icono != null) {
            Icon(icono, contentDescription = null, tint = colorTexto, modifier = Modifier.size(16.dp))
        }
        Text(
            text = texto,
            color = colorTexto,
            fontSize = 12.sp,
            fontWeight = FontWeight.SemiBold,
            letterSpacing = if (mono) 1.sp else 0.5.sp,
            fontFamily = if (mono) FontFamily.Monospace else FontFamily.Default
        )
    }
}

// Ícono dentro de un círculo tintado (filas de eventos en vivo)
@Composable
fun IconoCirculo(icono: ImageVector, color: Color, modifier: Modifier = Modifier, tamano: Dp = 44.dp) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .size(tamano)
            .background(color.tenue(0.12f), CircleShape)
            .border(1.dp, color.tenue(0.4f), CircleShape)
    ) {
        Icon(icono, contentDescription = null, tint = color, modifier = Modifier.size(tamano * 0.5f))
    }
}

// Botón redondo con borde (volver, buscar, filtros, ajustes)
@Composable
fun BotonCircular(
    icono: ImageVector,
    descripcion: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    tamano: Dp = 44.dp,
    color: Color = paleta.texto
) {
    Surface(
        onClick = onClick,
        shape = CircleShape,
        color = paleta.superficie,
        border = BorderStroke(1.dp, paleta.borde),
        modifier = modifier
            .size(tamano)
            .semantics { contentDescription = descripcion }
    ) {
        Box(contentAlignment = Alignment.Center) {
            Icon(icono, contentDescription = null, tint = color, modifier = Modifier.size(tamano * 0.48f))
        }
    }
}

// Marca del mockup: escudo azul, "INSERCODE" y "SEGURIDAD INTEGRAL"
@Composable
fun MarcaInsercode(modifier: Modifier = Modifier) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(14.dp),
        modifier = modifier
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(56.dp)
                .background(paleta.azul, RoundedCornerShape(16.dp))
        ) {
            Icon(Icons.Outlined.Shield, contentDescription = null, tint = Color.White, modifier = Modifier.size(30.dp))
        }
        Column {
            Text(
                text = "INSERCODE",
                color = paleta.texto,
                fontSize = 17.sp,
                fontWeight = FontWeight.ExtraBold,
                letterSpacing = 3.sp
            )
            Rotulo("Seguridad integral", tamano = 10.sp, color = paleta.textoSecundario)
        }
    }
}

// Campo de texto del mockup: rótulo arriba, ícono a la izquierda y esquinas de 16dp
@Composable
fun CampoGuardian(
    rotulo: String,
    valor: String,
    onCambio: (String) -> Unit,
    icono: ImageVector,
    modifier: Modifier = Modifier,
    placeholder: String? = null,
    error: String? = null,
    ayuda: String? = null,
    transformacion: VisualTransformation = VisualTransformation.None,
    teclado: KeyboardOptions = KeyboardOptions.Default,
    final: @Composable (() -> Unit)? = null
) {
    Column(modifier = modifier.fillMaxWidth()) {
        Rotulo(rotulo, modifier = Modifier.padding(start = 6.dp, bottom = 8.dp))
        OutlinedTextField(
            value = valor,
            onValueChange = onCambio,
            // El rótulo de arriba también nombra el campo para el lector de pantalla
            modifier = Modifier
                .fillMaxWidth()
                .semantics { contentDescription = rotulo },
            placeholder = placeholder?.let { { Text(it, color = paleta.textoTenue) } },
            leadingIcon = { Icon(icono, contentDescription = null, tint = paleta.textoSecundario) },
            trailingIcon = final,
            singleLine = true,
            isError = error != null,
            supportingText = (error ?: ayuda)?.let { { Text(it) } },
            visualTransformation = transformacion,
            keyboardOptions = teclado,
            shape = RoundedCornerShape(18.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = paleta.superficie,
                unfocusedContainerColor = paleta.superficie,
                errorContainerColor = paleta.superficie,
                focusedBorderColor = paleta.azul,
                unfocusedBorderColor = paleta.borde,
                focusedTextColor = paleta.texto,
                unfocusedTextColor = paleta.texto,
                unfocusedSupportingTextColor = paleta.textoTenue,
                focusedSupportingTextColor = paleta.textoTenue
            )
        )
    }
}
