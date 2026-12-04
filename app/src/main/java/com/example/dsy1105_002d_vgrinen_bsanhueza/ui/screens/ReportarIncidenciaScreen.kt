package com.example.dsy1105_002d_vgrinen_bsanhueza.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.BarraSuperiorGuardian
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.BotonPrincipal
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.BotonSecundario
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.ChipSeleccion
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.TarjetaGuardian
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.TextoSecundarioTarjeta
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.TituloSeccion
import kotlin.random.Random

// Tipos de incidencia que ofrece el formulario
private val TIPOS_INCIDENCIA = listOf("Intrusión", "Daño", "Falla técnica", "Acceso", "Otro")

// "Reportar incidencia" (botón de Inicio y Alertas en el mockup).
// Formulario simulado: valida lo básico y entrega un folio, pero no envía nada a la API.
@Composable
fun ReportarIncidenciaScreen(onVolver: () -> Unit) {
    var tipo by rememberSaveable { mutableStateOf<String?>(null) }
    var ubicacion by rememberSaveable { mutableStateOf("") }
    var descripcion by rememberSaveable { mutableStateOf("") }
    var conFoto by rememberSaveable { mutableStateOf(false) }
    var intentoEnviar by rememberSaveable { mutableStateOf(false) }
    var folio by rememberSaveable { mutableStateOf<String?>(null) }

    val errorTipo = if (intentoEnviar && tipo == null) "Elige un tipo de incidencia" else null
    val errorDescripcion =
        if (intentoEnviar && descripcion.isBlank()) "Describe brevemente lo ocurrido" else null

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        BarraSuperiorGuardian(
            titulo = "Reportar incidencia",
            subtitulo = "Formulario de demostración",
            onVolver = onVolver
        )

        Column(
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            val enviado = folio
            if (enviado != null) {
                TarjetaGuardian {
                    Text("Incidencia registrada", fontSize = 18.sp, fontWeight = FontWeight.Medium)
                    TextoSecundarioTarjeta(
                        "Folio $enviado · ${tipo.orEmpty()}. La central recibirá el aviso " +
                            "cuando el reporte se conecte al backend (por ahora es simulado).",
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }
                BotonPrincipal(texto = "Volver", onClick = onVolver, modifier = Modifier.fillMaxWidth())
                return@Column
            }

            TituloSeccion("Tipo")
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.horizontalScroll(rememberScrollState())
            ) {
                TIPOS_INCIDENCIA.forEach { opcion ->
                    ChipSeleccion(
                        texto = opcion,
                        seleccionado = opcion == tipo,
                        onClick = { tipo = opcion }
                    )
                }
            }
            errorTipo?.let { Text(it, color = MaterialTheme.colorScheme.error, fontSize = 13.sp) }

            OutlinedTextField(
                value = ubicacion,
                onValueChange = { ubicacion = it },
                label = { Text("Cámara o zona (opcional)") },
                singleLine = true,
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = descripcion,
                onValueChange = { descripcion = it },
                label = { Text("Descripción") },
                minLines = 3,
                shape = RoundedCornerShape(10.dp),
                isError = errorDescripcion != null,
                supportingText = { errorDescripcion?.let { Text(it) } },
                modifier = Modifier.fillMaxWidth()
            )

            BotonSecundario(
                texto = if (conFoto) "Foto adjunta (simulada) · Quitar" else "Adjuntar foto",
                onClick = { conFoto = !conFoto },
                modifier = Modifier.fillMaxWidth()
            )

            BotonPrincipal(
                texto = "Enviar a central",
                onClick = {
                    intentoEnviar = true
                    if (tipo != null && descripcion.isNotBlank()) {
                        folio = "INC-" + Random.nextInt(1000, 10000)
                    }
                },
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}
