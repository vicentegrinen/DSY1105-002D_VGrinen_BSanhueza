package com.example.dsy1105_002d_vgrinen_bsanhueza.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.dsy1105_002d_vgrinen_bsanhueza.model.Camara
import com.example.dsy1105_002d_vgrinen_bsanhueza.model.UiState
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.BannerAviso
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.BarraSuperiorGuardian
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.EstadoGuardian
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.TarjetaCamaraMockup
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.ZONA_TURNO
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.rememberHoraActual
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.theme.paleta
import com.example.dsy1105_002d_vgrinen_bsanhueza.viewmodel.CamarasViewModel

// Pestaña "Cámaras": todas las cámaras asignadas con la tarjeta del mockup (REC/OFFLINE,
// reloj y estado). Cada tarjeta abre la vista en vivo.
@Composable
fun CamarasScreen(
    viewModel: CamarasViewModel,
    onAbrirCamara: (String) -> Unit = {}
) {
    val estado by viewModel.estado.collectAsState()

    LaunchedEffect(Unit) { viewModel.cargar() }

    CamarasContenido(estado = estado, onReintentar = viewModel::cargar, onAbrirCamara = onAbrirCamara)
}

// Sin ViewModel: solo dibuja el estado que recibe (se puede probar con Compose UI Test)
@Composable
fun CamarasContenido(
    estado: UiState<List<Camara>>,
    onReintentar: () -> Unit,
    onAbrirCamara: (String) -> Unit = {}
) {
    val hora = rememberHoraActual()
    val lista = datosDe(estado)
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(paleta.fondo)
    ) {
        BarraSuperiorGuardian(
            titulo = "Cámaras Asignadas",
            subtitulo = lista?.let { "${it.count { c -> c.enLinea }} de ${it.size} en línea • $ZONA_TURNO" }
                ?: "Cargando…",
            puntoSubtitulo = paleta.verde
        )

        EstadoGuardian(estado, onReintentar, Modifier.weight(1f)) { camaras, mensajeError ->
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                contentPadding = PaddingValues(start = 18.dp, end = 18.dp, bottom = 18.dp),
                horizontalArrangement = Arrangement.spacedBy(14.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                if (mensajeError != null) {
                    item(span = { GridItemSpan(maxLineSpan) }) { BannerAviso(mensajeError, onClick = onReintentar) }
                }
                items(camaras, key = { it.id }) { camara ->
                    TarjetaCamaraMockup(camara = camara, hora = hora, onClick = { onAbrirCamara(camara.id) })
                }
            }
        }
    }
}
