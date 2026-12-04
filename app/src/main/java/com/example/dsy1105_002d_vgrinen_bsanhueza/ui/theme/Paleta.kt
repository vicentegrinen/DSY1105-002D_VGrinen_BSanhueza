package com.example.dsy1105_002d_vgrinen_bsanhueza.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import com.example.dsy1105_002d_vgrinen_bsanhueza.model.Prioridad

// Paleta del mockup (INSERCODE Design System). La versión oscura es la del mockup;
// la clara se usa cuando el usuario apaga "Modo oscuro" en Perfil.
@Immutable
data class PaletaGuardian(
    val oscura: Boolean,
    val fondo: Color,           // fondo de las pantallas
    val fondoElevado: Color,    // barra inferior y encabezados
    val superficie: Color,      // tarjetas y campos
    val superficieAlta: Color,  // elementos dentro de una tarjeta
    val borde: Color,
    val texto: Color,
    val textoSecundario: Color,
    val textoTenue: Color,
    val azul: Color,            // botones y selección
    val azulClaro: Color,       // enlaces y "Ver todas"
    val verde: Color,
    val rojo: Color,
    val ambar: Color,
    val morado: Color,
    val visor: Color            // fondo de las vistas de cámara (siempre oscuro)
)

val PaletaOscura = PaletaGuardian(
    oscura = true,
    fondo = Color(0xFF0B1220),
    fondoElevado = Color(0xFF0E1729),
    superficie = Color(0xFF141E33),
    superficieAlta = Color(0xFF1B2740),
    borde = Color(0xFF26334D),
    texto = Color(0xFFF1F5F9),
    textoSecundario = Color(0xFF94A3B8),
    textoTenue = Color(0xFF64748B),
    azul = Color(0xFF2563EB),
    azulClaro = Color(0xFF4F8EF7),
    verde = Color(0xFF22C55E),
    rojo = Color(0xFFEF4444),
    ambar = Color(0xFFF59E0B),
    morado = Color(0xFFA78BFA),
    visor = Color(0xFF0D1626)
)

val PaletaClara = PaletaGuardian(
    oscura = false,
    fondo = Color(0xFFF4F6FA),
    fondoElevado = Color(0xFFFFFFFF),
    superficie = Color(0xFFFFFFFF),
    superficieAlta = Color(0xFFEEF1F7),
    borde = Color(0xFFDDE3EE),
    texto = Color(0xFF14213D),
    textoSecundario = Color(0xFF46526B),
    textoTenue = Color(0xFF6B7891),
    azul = Color(0xFF1D4ED8),
    azulClaro = Color(0xFF1D4ED8),
    verde = Color(0xFF15803D),
    rojo = Color(0xFFB91C1C),
    ambar = Color(0xFFB45309),
    morado = Color(0xFF7C3AED),
    visor = Color(0xFF0D1626)
)

val LocalPaleta = staticCompositionLocalOf { PaletaOscura }

// Acceso corto desde cualquier composable: paleta.azul, paleta.superficie, ...
val paleta: PaletaGuardian
    @Composable @ReadOnlyComposable get() = LocalPaleta.current

// Fondo tenue de un color (íconos en caja, chips, tarjetas de estado)
fun Color.tenue(alfa: Float = 0.15f): Color = copy(alpha = alfa)

// Color de cada prioridad: crítica (rojo), media (ámbar), baja (verde)
@Composable
@ReadOnlyComposable
fun Prioridad.color(): Color = when (this) {
    Prioridad.CRITICA -> paleta.rojo
    Prioridad.MEDIA -> paleta.ambar
    Prioridad.BAJA -> paleta.verde
}
