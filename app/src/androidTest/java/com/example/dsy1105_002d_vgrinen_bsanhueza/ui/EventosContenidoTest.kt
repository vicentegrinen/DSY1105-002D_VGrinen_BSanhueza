package com.example.dsy1105_002d_vgrinen_bsanhueza.ui

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.hasScrollToNodeAction
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.performScrollToNode
import androidx.compose.ui.test.performClick
import com.example.dsy1105_002d_vgrinen_bsanhueza.model.EstadoAtencion
import com.example.dsy1105_002d_vgrinen_bsanhueza.model.Evento
import com.example.dsy1105_002d_vgrinen_bsanhueza.model.Prioridad
import com.example.dsy1105_002d_vgrinen_bsanhueza.model.UiState
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.screens.EventosContenido
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.theme.DSY1105002D_VGrinen_BSanhuezaTheme
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test

// Guía 15: pruebas de interfaz de la lista de eventos (Compose UI Test + JUnit4).
// Se dibuja EventosContenido, que no depende del ViewModel: recibe el estado ya armado.
class EventosContenidoTest {

    @get:Rule
    val composeRule = createComposeRule()

    private val eventos = listOf(
        eventoDePruebaUi(id = "EV-0003", titulo = "Puerta forzada"),
        eventoDePruebaUi(
            id = "EV-0002",
            titulo = "Cámara obstruida",
            prioridad = Prioridad.MEDIA,
            estado = EstadoAtencion.EN_ATENCION
        ),
        eventoDePruebaUi(
            id = "EV-0001",
            titulo = "Ronda sin novedad",
            prioridad = Prioridad.BAJA,
            estado = EstadoAtencion.ATENDIDA
        )
    )

    private fun mostrar(
        estado: UiState<List<Evento>>,
        onReintentar: () -> Unit = {},
        onAbrirEvento: (String) -> Unit = {}
    ) {
        composeRule.setContent {
            DSY1105002D_VGrinen_BSanhuezaTheme {
                EventosContenido(
                    estado = estado,
                    onReintentar = onReintentar,
                    onAbrirEvento = onAbrirEvento
                )
            }
        }
    }

    // La lista es perezosa: se desplaza hasta el evento antes de comprobarlo
    private fun verEvento(titulo: String) =
        composeRule.onNode(hasScrollToNodeAction()).performScrollToNode(hasText(titulo))

    @Test
    fun laListaMuestraElTituloDeCadaEvento() {
        mostrar(UiState.Exito(eventos))

        // Los tres eventos son de la misma hora: quedan en un grupo de "3 eventos"
        composeRule.onNodeWithText("3 eventos").performScrollTo().assertIsDisplayed()
        listOf("Puerta forzada", "Cámara obstruida", "Ronda sin novedad").forEach {
            verEvento(it)
            composeRule.onNodeWithText(it).assertIsDisplayed()
        }
    }

    @Test
    fun laPestanaAccesosDejaSoloLosAccesos() {
        mostrar(UiState.Exito(eventos))

        composeRule.onNodeWithText("Accesos").performClick()

        verEvento("Puerta forzada")
        composeRule.onNodeWithText("Puerta forzada").assertIsDisplayed()
        composeRule.onNodeWithText("Ronda sin novedad").assertDoesNotExist()
    }

    @Test
    fun alTocarUnEventoSeAbreSuDetalle() {
        var abierto: String? = null
        mostrar(UiState.Exito(eventos), onAbrirEvento = { abierto = it })

        verEvento("Cámara obstruida")
        composeRule.onNodeWithText("Cámara obstruida").performClick()

        assertEquals("EV-0002", abierto)
    }

    @Test
    fun sinConexionYSinDatosSeVeElBannerDeErrorConReintentar() {
        var reintentos = 0
        mostrar(
            UiState.Error("Sin conexión. Revisa tu red e inténtalo de nuevo."),
            onReintentar = { reintentos++ }
        )

        composeRule
            .onNodeWithText("Sin conexión. Revisa tu red e inténtalo de nuevo.")
            .assertIsDisplayed()
        composeRule.onNodeWithText("Reintentar").performClick()

        assertEquals(1, reintentos)
    }

    @Test
    fun sinConexionConDatosGuardadosSeVeElBannerYLaLista() {
        mostrar(UiState.Error("Sin conexión. Mostrando datos guardados.", eventos))

        composeRule.onNodeWithText("Sin conexión. Mostrando datos guardados.").assertIsDisplayed()
        composeRule.onNodeWithText("Reintentar").assertIsDisplayed()
        verEvento("Puerta forzada")
        composeRule.onNodeWithText("Puerta forzada").assertIsDisplayed()
    }

    @Test
    fun unaListaVaciaAvisaQueNoHayEventos() {
        mostrar(UiState.Exito(emptyList()))

        composeRule.onNodeWithText("No hay eventos para este filtro.").performScrollTo().assertIsDisplayed()
    }
}
