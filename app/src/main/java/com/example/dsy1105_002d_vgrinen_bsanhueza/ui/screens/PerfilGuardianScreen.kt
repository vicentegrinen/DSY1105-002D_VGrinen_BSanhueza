package com.example.dsy1105_002d_vgrinen_bsanhueza.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.Logout
import androidx.compose.material.icons.outlined.CheckCircleOutline
import androidx.compose.material.icons.outlined.DarkMode
import androidx.compose.material.icons.outlined.Description
import androidx.compose.material.icons.outlined.Devices
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.Key
import androidx.compose.material.icons.outlined.NotificationImportant
import androidx.compose.material.icons.outlined.NotificationsNone
import androidx.compose.material.icons.outlined.Place
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.outlined.SupportAgent
import androidx.compose.material.icons.outlined.Verified
import androidx.compose.material.icons.outlined.VerifiedUser
import androidx.compose.material.icons.outlined.Videocam
import androidx.compose.material.icons.outlined.WarningAmber
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.dsy1105_002d_vgrinen_bsanhueza.model.Rol
import com.example.dsy1105_002d_vgrinen_bsanhueza.model.Seccion
import com.example.dsy1105_002d_vgrinen_bsanhueza.model.secciones
import com.example.dsy1105_002d_vgrinen_bsanhueza.navegation.Rutas
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.BarraSuperiorGuardian
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.BotonCircular
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.BotonSecundario
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.FilaOpcion
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.Pildora
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.Rotulo
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.SeparadorFilas
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.TarjetaGuardian
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.ZONA_TURNO
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.theme.paleta
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.theme.tenue

// Versión que muestra el pie del Perfil (como el mockup)
private const val VERSION_APP = "Insercode v1.2.0"

// Pestaña "Mi Perfil" del mockup: cabecera con avatar, resumen del turno y las secciones
// MI CUENTA, SEGURIDAD y APP, más "Cerrar Sesión". El engranaje abre las herramientas
// de prueba y los módulos de las guías anteriores.
// No confundir con PerfilScreen, que es la pantalla de cámara y galería (Guía 13).
@Composable
fun PerfilGuardianScreen(
    correo: String,
    rol: Rol?,
    onAbrirModulo: (ruta: String) -> Unit,
    onCerrarSesion: () -> Unit,
    // Cambia a otra pestaña de la barra inferior (Cámaras, Eventos)
    onAbrirPestana: (ruta: String) -> Unit = onAbrirModulo,
    modoOscuro: Boolean = true,
    onModoOscuro: (Boolean) -> Unit = {},
    camarasAsignadas: Int? = null,
    alertasResueltas: Int? = null
) {
    // Preferencias del mockup (simuladas: viven solo mientras la app está abierta)
    var dosPasos by rememberSaveable { mutableStateOf(true) }
    var notificacionesPush by rememberSaveable { mutableStateOf(true) }
    var alertasCriticas by rememberSaveable { mutableStateOf(true) }
    val secciones = rol?.secciones().orEmpty()
    // En el mockup el Operador es el "Guardián" del turno
    val nombreRol = when (rol) {
        Rol.OPERADOR, null -> "Guardián"
        else -> rol.etiqueta
    }

    Column(modifier = Modifier.fillMaxSize().background(paleta.fondo)) {
        BarraSuperiorGuardian(titulo = "Mi Perfil", subtitulo = "Cuenta y preferencias del turno") {
            BotonCircular(Icons.Outlined.Settings, "Herramientas y ajustes", { onAbrirModulo(Rutas.HERRAMIENTAS) }, tamano = 52.dp)
        }

        Column(
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 18.dp)
                .padding(bottom = 20.dp)
        ) {
            // Cabecera: avatar, nombre — rol, correo, verificado, zona y turno
            TarjetaGuardian(relleno = PaddingValues(18.dp)) {
                Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    Box {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .size(78.dp)
                                .background(Brush.linearGradient(listOf(paleta.azul, Color(0xFF6366F1))), CircleShape)
                                .border(3.dp, paleta.azul.tenue(0.5f), CircleShape)
                        ) {
                            Text(inicialesDe(correo), color = Color.White, fontSize = 26.sp, fontWeight = FontWeight.Bold)
                        }
                        Box(
                            Modifier.align(Alignment.BottomEnd).size(22.dp)
                                .background(paleta.superficie, CircleShape).padding(3.dp)
                                .background(paleta.verde, CircleShape)
                        )
                    }
                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(
                            buildAnnotatedString {
                                withStyle(SpanStyle(color = paleta.texto, fontWeight = FontWeight.Bold)) { append(nombreVisible(correo)) }
                                withStyle(SpanStyle(color = paleta.textoSecundario, fontWeight = FontWeight.SemiBold)) { append(" — $nombreRol") }
                            },
                            fontSize = 20.sp
                        )
                        Text(correo.ifBlank { "Usuario de prueba" }, color = paleta.textoSecundario, fontSize = 14.sp)
                        Pildora("Correo verificado", paleta.verde, icono = Icons.Outlined.CheckCircleOutline)
                    }
                }
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.padding(top = 14.dp)) {
                    Pildora("$nombreRol • $ZONA_TURNO", paleta.azul, icono = Icons.Outlined.Place,
                        relleno = paleta.azul, colorTexto = Color.White)
                    Pildora("Turno Activo", paleta.verde, conPunto = true)
                }
            }

            // Resumen del turno: horario, cámaras y alertas resueltas
            TarjetaGuardian(relleno = PaddingValues(vertical = 16.dp)) {
                Row(modifier = Modifier.height(IntrinsicSize.Min)) {
                    ResumenPerfil(Icons.Outlined.Schedule, "14:00 – 22:00", "Turno", Modifier.weight(1f))
                    Box(Modifier.width(1.dp).fillMaxHeight().background(paleta.borde))
                    ResumenPerfil(Icons.Outlined.Videocam, camarasAsignadas?.let { "$it asignadas" } ?: "—", "Cámaras", Modifier.weight(1f))
                    Box(Modifier.width(1.dp).fillMaxHeight().background(paleta.borde))
                    ResumenPerfil(Icons.Outlined.WarningAmber, alertasResueltas?.let { "$it resueltas" } ?: "—", "Alertas hoy", Modifier.weight(1f))
                }
            }

            // MI CUENTA
            Rotulo("Mi cuenta", tamano = 14.sp, color = paleta.textoSecundario, modifier = Modifier.padding(top = 6.dp))
            TarjetaGuardian(relleno = PaddingValues(0.dp)) {
                if (Seccion.CAMARAS in secciones) {
                    FilaOpcion(Icons.Outlined.Videocam, "Mis cámaras asignadas",
                        etiqueta = camarasAsignadas?.toString(), onClick = { onAbrirPestana(Rutas.CAMARAS) })
                    SeparadorFilas()
                }
                if (Seccion.EVENTOS in secciones) {
                    FilaOpcion(Icons.Outlined.History, "Historial de turnos", subtitulo = "Turnos anteriores y registros",
                        onClick = { onAbrirPestana(Rutas.EVENTOS) })
                    SeparadorFilas()
                }
                FilaOpcion(Icons.Outlined.Verified, "Certificado de guardia / Credencial", subtitulo = "Documento vigente",
                    onClick = { onAbrirModulo(Rutas.informacion(TemaInformacion.CREDENCIAL)) })
            }

            // SEGURIDAD
            Rotulo("Seguridad", tamano = 14.sp, color = paleta.textoSecundario, modifier = Modifier.padding(top = 6.dp))
            TarjetaGuardian(relleno = PaddingValues(0.dp)) {
                FilaOpcion(Icons.Outlined.Key, "Cambiar contraseña", onClick = { onAbrirModulo(Rutas.CAMBIAR_CLAVE) })
                SeparadorFilas()
                FilaOpcion(Icons.Outlined.Devices, "Sesiones activas", subtitulo = "Dispositivo actual", etiqueta = "1 dispositivo",
                    onClick = { onAbrirModulo(Rutas.informacion(TemaInformacion.SESIONES)) })
                SeparadorFilas()
                FilaOpcion(Icons.Outlined.VerifiedUser, "Verificación en 2 pasos",
                    subtitulo = if (dosPasos) "Protección adicional activada" else "Desactivada",
                    interruptor = dosPasos, onInterruptor = { dosPasos = it })
                SeparadorFilas()
                FilaOpcion(Icons.Outlined.NotificationsNone, "Notificaciones Push",
                    subtitulo = if (notificacionesPush) "Avisos activados" else "Avisos desactivados",
                    interruptor = notificacionesPush, onInterruptor = { notificacionesPush = it })
                SeparadorFilas()
                FilaOpcion(Icons.Outlined.NotificationImportant, "Alertas críticas", subtitulo = "Siempre visibles y sonoras",
                    interruptor = alertasCriticas, onInterruptor = { alertasCriticas = it })
            }

            // APP
            Rotulo("App", tamano = 14.sp, color = paleta.textoSecundario, modifier = Modifier.padding(top = 6.dp))
            TarjetaGuardian(relleno = PaddingValues(0.dp)) {
                FilaOpcion(Icons.Outlined.DarkMode, "Modo oscuro",
                    subtitulo = if (modoOscuro) "Tema oscuro aplicado" else "Tema claro aplicado",
                    interruptor = modoOscuro, onInterruptor = onModoOscuro)
                SeparadorFilas()
                FilaOpcion(Icons.Outlined.SupportAgent, "Ayuda y soporte Insercode", subtitulo = "Guías y contacto",
                    onClick = { onAbrirModulo(Rutas.informacion(TemaInformacion.AYUDA)) })
                SeparadorFilas()
                FilaOpcion(Icons.Outlined.Description, "Términos y políticas de seguridad",
                    onClick = { onAbrirModulo(Rutas.informacion(TemaInformacion.TERMINOS)) })
            }

            BotonSecundario(
                texto = "Cerrar Sesión",
                onClick = onCerrarSesion,
                icono = Icons.AutoMirrored.Outlined.Logout,
                color = paleta.rojo,
                colorBorde = paleta.rojo.tenue(0.45f),
                fondo = paleta.rojo.tenue(0.1f),
                modifier = Modifier.fillMaxWidth().padding(top = 8.dp)
            )
            Text(
                "$VERSION_APP • Protegido",
                color = paleta.textoTenue,
                fontSize = 13.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Composable
private fun ResumenPerfil(icono: ImageVector, valor: String, rotulo: String, modifier: Modifier) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(4.dp),
        modifier = modifier.padding(horizontal = 6.dp).semantics(mergeDescendants = true) {}
    ) {
        Icon(icono, null, tint = paleta.azulClaro, modifier = Modifier.size(24.dp))
        Text(valor, color = paleta.texto, fontSize = 14.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
        Text(rotulo, color = paleta.textoSecundario, fontSize = 12.sp)
    }
}
