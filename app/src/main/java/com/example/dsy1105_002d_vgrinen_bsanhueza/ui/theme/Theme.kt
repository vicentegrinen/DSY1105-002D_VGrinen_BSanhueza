package com.example.dsy1105_002d_vgrinen_bsanhueza.ui.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.graphics.Color

// Los componentes de Material 3 (campos, interruptores, casillas) toman estos colores,
// derivados de la paleta del mockup.
private fun esquemaDe(p: PaletaGuardian): ColorScheme {
    val base = if (p.oscura) darkColorScheme() else lightColorScheme()
    return base.copy(
        primary = p.azul,
        onPrimary = Color.White,
        primaryContainer = p.azul.tenue(0.18f),
        onPrimaryContainer = p.azulClaro,
        secondary = p.azul,
        onSecondary = Color.White,
        secondaryContainer = p.azul.tenue(0.18f),
        onSecondaryContainer = p.azulClaro,
        tertiary = p.verde,
        background = p.fondo,
        onBackground = p.texto,
        surface = p.superficie,
        onSurface = p.texto,
        surfaceVariant = p.superficieAlta,
        onSurfaceVariant = p.textoSecundario,
        surfaceContainerLowest = p.fondo,
        surfaceContainerLow = p.superficie,
        surfaceContainer = p.superficie,
        surfaceContainerHigh = p.superficieAlta,
        surfaceContainerHighest = p.superficieAlta,
        outline = p.borde,
        outlineVariant = p.borde,
        error = p.rojo,
        onError = Color.White,
        errorContainer = p.rojo.tenue(),
        onErrorContainer = p.rojo
    )
}

// Tema de la app. Parte oscuro, como el mockup; "Modo oscuro" en Perfil lo cambia.
@Composable
fun DSY1105002D_VGrinen_BSanhuezaTheme(
    modoOscuro: Boolean = true,
    content: @Composable () -> Unit
) {
    val p = if (modoOscuro) PaletaOscura else PaletaClara
    CompositionLocalProvider(LocalPaleta provides p) {
        MaterialTheme(
            colorScheme = esquemaDe(p),
            typography = Typography,
            content = content
        )
    }
}
