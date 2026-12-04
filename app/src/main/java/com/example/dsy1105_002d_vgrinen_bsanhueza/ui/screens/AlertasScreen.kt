package com.example.dsy1105_002d_vgrinen_bsanhueza.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.WarningAmber
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.dsy1105_002d_vgrinen_bsanhueza.model.EstadoAtencion
import com.example.dsy1105_002d_vgrinen_bsanhueza.model.Evento
import com.example.dsy1105_002d_vgrinen_bsanhueza.model.Prioridad
import com.example.dsy1105_002d_vgrinen_bsanhueza.model.UiState
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.BannerAviso
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.BarraSuperiorGuardian
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.BotonPrincipal
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.EstadoGuardian
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.Rotulo
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.TarjetaGuardian
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.TextoSecundarioTarjeta
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.theme.paleta
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.theme.tenue
import com.example.dsy1105_002d_vgrinen_bsanhueza.viewmodel.EventosViewModel

// Pestaña "Alertas": lo que aún requiere atención (pendiente o en atención), con las
// críticas primero. Cada alerta abre la pantalla "Alerta Crítica" del mockup.
@Composable
fun AlertasScreen(
    viewModel: EventosViewModel,
    onAbrirAlerta: (String) -> Unit,
    onReportarIncidencia: () -> Unit
) {
    val estado by viewModel.estado.collectAsState()

    // Se recarga al entrar: refleja lo que se atendió en el detalle
    LaunchedEffect(Unit) { viewModel.cargar() }

    AlertasContenido(estado, viewModel::cargar, onAbrirAlerta, onReportarIncidencia)
}

// Sin ViewModel: solo dibuja el estado que recibe. "estado" trae todos los eventos.
@Composable
fun AlertasContenido(
    estado: UiState<List<Evento>>,
    onReintentar: () -> Unit,
    onAbrirAlerta: (String) -> Unit,
    onReportarIncidencia: () -> Unit
) {
    val activas = datosDe(estado)?.let { alertasActivas(it) }
    Column(modifier = Modifier.fillMaxSize().background(paleta.fondo)) {
        BarraSuperiorGuardian(
            titulo = "Alertas",
            subtitulo = activas?.let { if (it.size == 1) "1 alerta activa" else "${it.size} alertas activas" } ?: "Cargando…",
            puntoSubtitulo = paleta.rojo
        )

        EstadoGuardian(estado, onReintentar, Modifier.weight(1f)) { _, mensajeError ->
            val lista = activas.orEmpty()
            LazyColumn(
                contentPadding = PaddingValues(start = 18.dp, end = 18.dp, bottom = 18.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                if (mensajeError != null) item { BannerAviso(mensajeError, onClick = onReintentar) }
                item {
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        Contador("Críticas", lista.count { it.prioridad == Prioridad.CRITICA }, paleta.rojo, Modifier.weight(1f))
                        Contador("Pendientes", lista.count { it.estado == EstadoAtencion.PENDIENTE }, paleta.ambar, Modifier.weight(1f))
                        Contador("En atención", lista.count { it.estado == EstadoAtencion.EN_ATENCION }, paleta.verde, Modifier.weight(1f))
                    }
                }
                item {
                    // Protocolo del mockup
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        modifier = Modifier.fillMaxWidth()
                            .background(paleta.rojo.tenue(0.08f), RoundedCornerShape(18.dp))
                            .border(1.dp, paleta.rojo.tenue(0.35f), RoundedCornerShape(18.dp))
                            .padding(16.dp)
                    ) {
                        Icon(Icons.Outlined.WarningAmber, null, tint = paleta.rojo, modifier = Modifier.size(22.dp))
                        Text(
                            buildAnnotatedString {
                                withStyle(SpanStyle(color = paleta.rojo, fontWeight = FontWeight.SemiBold)) { append("Protocolo Insercode: ") }
                                withStyle(SpanStyle(color = paleta.textoSecundario)) {
                                    append("Confirmar en menos de 2 minutos o se escala automáticamente a Central y Jefe de Seguridad.")
                                }
                            },
                            fontSize = 14.sp
                        )
                    }
                }
                item { Rotulo("Alertas activas", tamano = 13.sp, modifier = Modifier.padding(top = 4.dp)) }
                if (lista.isEmpty()) {
                    item { TarjetaGuardian { TextoSecundarioTarjeta("Sin alertas activas. Todo está atendido.") } }
                }
                items(lista, key = { it.id }) { evento ->
                    TarjetaHistorial(evento, onClick = { onAbrirAlerta(evento.id) })
                }
                item {
                    BotonPrincipal(
                        texto = "Reportar Incidencia",
                        onClick = onReportarIncidencia,
                        icono = Icons.Outlined.WarningAmber,
                        modifier = Modifier.fillMaxWidth().padding(top = 4.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun Contador(rotulo: String, valor: Int, color: Color, modifier: Modifier) {
    Column(
        modifier = modifier
            .background(color.tenue(0.1f), RoundedCornerShape(16.dp))
            .border(1.dp, color.tenue(0.35f), RoundedCornerShape(16.dp))
            .semantics(mergeDescendants = true) {}
            .padding(12.dp),
        horizontalAlignment = Alignment.Start
    ) {
        Rotulo(rotulo, color = color, tamano = 11.sp)
        Text(valor.toString(), color = paleta.texto, fontSize = 26.sp, fontWeight = FontWeight.Bold)
    }
}

// Alertas activas: no atendidas, las críticas primero y, dentro de cada prioridad, la más reciente
internal fun alertasActivas(eventos: List<Evento>): List<Evento> =
    eventos
        .filter { it.estado != EstadoAtencion.ATENDIDA }
        .sortedWith(compareBy<Evento> { it.prioridad.ordinal }.thenByDescending { it.fechaHora })
