package com.example.dsy1105_002d_vgrinen_bsanhueza.ui.screens

import android.Manifest
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AddAPhoto
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.CloudOff
import androidx.compose.material.icons.outlined.NotificationAdd
import androidx.compose.material.icons.outlined.PersonAddAlt
import androidx.compose.material.icons.outlined.Storage
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.dsy1105_002d_vgrinen_bsanhueza.notificaciones.NotificadorGuardian
import com.example.dsy1105_002d_vgrinen_bsanhueza.remote.ApiSimulada
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.BarraSuperiorGuardian
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.FilaOpcion
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.Rotulo
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.SeparadorFilas
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.TarjetaGuardian
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.TextoSecundarioTarjeta
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.theme.paleta

private const val NOTIFICACION_ENVIADA = "Notificación enviada. Revisa la barra de notificaciones."

// Perfil > engranaje: herramientas para probar la app (sin conexión, notificación de prueba)
// y los módulos de las guías anteriores, que no forman parte del mockup.
@Composable
fun HerramientasScreen(
    onAbrirModulo: (ruta: String) -> Unit,
    onVolver: () -> Unit
) {
    // Interruptor de prueba: hace fallar las llamadas de la API simulada
    var sinConexion by remember { mutableStateOf(ApiSimulada.sinConexion) }

    // Notificación de prueba: resultado que se muestra bajo la opción
    val contexto = LocalContext.current
    var avisoNotificacion by remember { mutableStateOf<String?>(null) }
    val pedirPermiso = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { concedido ->
        avisoNotificacion =
            if (concedido && NotificadorGuardian.enviarPrueba(contexto)) NOTIFICACION_ENVIADA
            else "Sin permiso de notificaciones. Puedes activarlo en los ajustes de la app."
    }

    Column(modifier = Modifier.fillMaxSize().background(paleta.fondo)) {
        BarraSuperiorGuardian(titulo = "Herramientas", subtitulo = "Pruebas y módulos de las guías", onVolver = onVolver)

        Column(
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.weight(1f).verticalScroll(rememberScrollState()).padding(horizontal = 18.dp).padding(bottom = 20.dp)
        ) {
            Rotulo("Herramientas de prueba", tamano = 14.sp)
            TarjetaGuardian(relleno = PaddingValues(0.dp)) {
                FilaOpcion(
                    Icons.Outlined.CloudOff, "Simular sin conexión",
                    subtitulo = "Hace fallar la API de prueba para ver el aviso de error",
                    interruptor = sinConexion,
                    onInterruptor = {
                        sinConexion = it
                        ApiSimulada.sinConexion = it
                    }
                )
                SeparadorFilas()
                FilaOpcion(
                    Icons.Outlined.NotificationAdd, "Enviar notificación de prueba",
                    subtitulo = "Notificación local con un dato ficticio",
                    onClick = {
                        if (NotificadorGuardian.tienePermiso(contexto)) {
                            NotificadorGuardian.enviarPrueba(contexto)
                            avisoNotificacion = NOTIFICACION_ENVIADA
                        } else {
                            // Android muestra su diálogo; la respuesta llega a "pedirPermiso"
                            pedirPermiso.launch(Manifest.permission.POST_NOTIFICATIONS)
                        }
                    }
                )
            }
            avisoNotificacion?.let { TextoSecundarioTarjeta(it) }

            Rotulo("Módulos de guías anteriores", tamano = 14.sp)
            TarjetaGuardian(relleno = PaddingValues(0.dp)) {
                FilaOpcion(Icons.Outlined.AddAPhoto, "Foto de perfil", subtitulo = "Cámara y galería", onClick = { onAbrirModulo("perfil") })
                SeparadorFilas()
                FilaOpcion(Icons.Outlined.AutoAwesome, "Modo especial", subtitulo = "Estado, DataStore y animaciones", onClick = { onAbrirModulo("modo_especial") })
                SeparadorFilas()
                FilaOpcion(Icons.Outlined.PersonAddAlt, "Registro integral", subtitulo = "Room y cámara", onClick = { onAbrirModulo("registro") })
                SeparadorFilas()
                FilaOpcion(Icons.Outlined.Storage, "Usuarios guardados", subtitulo = "Listado offline", onClick = { onAbrirModulo("listado") })
            }
        }
    }
}
