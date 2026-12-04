package com.example.dsy1105_002d_vgrinen_bsanhueza.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.BarraSuperiorGuardian
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.TarjetaGuardian
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.TextoSecundarioTarjeta
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.TituloSeccion

// Temas informativos de Perfil > App. El nombre es el que viaja en la ruta.
enum class TemaInformacion(val titulo: String, val secciones: List<Pair<String, String>>) {
    AYUDA(
        "Ayuda y soporte Insercode",
        listOf(
            "Alertas" to "Las alertas críticas aparecen primero en la pestaña Alertas. " +
                "Ábrelas para tomarlas, escalarlas o marcarlas como atendidas.",
            "Cámaras" to "Toca una cámara para ver su vista simulada, sus controles y el estado del dispositivo.",
            "Incidencias" to "Usa \"Reportar incidencia\" desde Inicio o Alertas para dejar registro de algo " +
                "que la cámara no detectó.",
            "Contacto" to "Central de monitoreo y soporte: datos de contacto ficticios en esta versión."
        )
    ),
    CREDENCIAL(
        "Certificado de guardia",
        listOf(
            "Credencial" to "Credencial de guardia vigente (dato de demostración). En la versión final se mostrará el documento emitido por la empresa.",
            "Vigencia" to "Vigente hasta el 31-12-2027 (ficticio).",
            "Uso" to "Muestra esta credencial cuando la jefatura de turno la solicite."
        )
    ),
    SESIONES(
        "Sesiones activas",
        listOf(
            "Dispositivo actual" to "Este teléfono: sesión iniciada ahora. Es el único dispositivo con sesión abierta.",
            "Cerrar sesiones" to "Para cerrar la sesión de este dispositivo usa \"Cerrar Sesión\" en Mi Perfil."
        )
    ),
    TERMINOS(
        "Términos y políticas de seguridad",
        listOf(
            "Uso académico" to "Modo Guardián es un MVP académico. Todos los datos son ficticios o simulados.",
            "Privacidad" to "La app no se conecta a cámaras ni a sistemas reales y no recopila datos personales.",
            "Contraseñas" to "Las contraseñas de las cuentas creadas se guardan solo como hash con sal en el teléfono."
        )
    );

    companion object {
        fun desde(nombre: String?): TemaInformacion =
            entries.firstOrNull { it.name.equals(nombre, ignoreCase = true) } ?: AYUDA
    }
}

@Composable
fun InformacionScreen(tema: TemaInformacion, onVolver: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        BarraSuperiorGuardian(titulo = tema.titulo, onVolver = onVolver)
        Column(
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            tema.secciones.forEach { (titulo, texto) ->
                TarjetaGuardian {
                    TituloSeccion(titulo)
                    TextoSecundarioTarjeta(texto, modifier = Modifier.padding(top = 4.dp))
                }
            }
        }
    }
}
