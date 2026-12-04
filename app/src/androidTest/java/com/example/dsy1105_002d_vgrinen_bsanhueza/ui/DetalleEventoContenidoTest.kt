package com.example.dsy1105_002d_vgrinen_bsanhueza.ui

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import com.example.dsy1105_002d_vgrinen_bsanhueza.model.EstadoAtencion
import com.example.dsy1105_002d_vgrinen_bsanhueza.model.Evento
import com.example.dsy1105_002d_vgrinen_bsanhueza.model.UiState
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.screens.DetalleEventoContenido
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.theme.DSY1105002D_VGrinen_BSanhuezaTheme
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test

// Guía 15: pruebas de interfaz de la pantalla "Alerta Crítica" (Compose UI Test + JUnit4),
// centradas en las acciones requeridas del mockup.
class DetalleEventoContenidoTest {

    @get:Rule
    val composeRule = createComposeRule()

    private val confirmar = "Confirmar Alerta - Enviar a Central"

    private fun mostrar(
        evento: Evento,
        enviando: Boolean = false,
        errorAccion: String? = null,
        puedeRegistrarAcciones: Boolean = true,
        onConfirmar: () -> Unit = {},
        onFalsaAlarma: () -> Unit = {},
        onMarcarAtendido: () -> Unit = {}
    ) {
        composeRule.setContent {
            DSY1105002D_VGrinen_BSanhuezaTheme {
                DetalleEventoContenido(
                    estado = UiState.Exito(evento),
                    enviando = enviando,
                    errorAccion = errorAccion,
                    onConfirmar = onConfirmar,
                    onFalsaAlarma = onFalsaAlarma,
                    onMarcarAtendido = onMarcarAtendido,
                    onDescartarError = {},
                    onReintentar = {},
                    onVolver = {},
                    puedeRegistrarAcciones = puedeRegistrarAcciones
                )
            }
        }
    }

    @Test
    fun unaAlertaPendienteSeConfirmaYSeEnviaACentral() {
        var veces = 0
        mostrar(eventoDePruebaUi(), onConfirmar = { veces++ })

        composeRule.onNodeWithText("Alerta Crítica").assertIsDisplayed()
        composeRule.onNodeWithText(confirmar)
            .performScrollTo()
            .assertIsDisplayed()
            .assertIsEnabled()
            .performClick()

        assertEquals(1, veces)
    }

    @Test
    fun falsaAlarmaAvisaAlTocarla() {
        var veces = 0
        mostrar(eventoDePruebaUi(), onFalsaAlarma = { veces++ })

        composeRule.onNodeWithText("Falsa Alarma").performScrollTo().performClick()

        assertEquals(1, veces)
    }

    @Test
    fun unaAlertaEnAtencionSeMarcaComoAtendida() {
        var veces = 0
        mostrar(eventoDePruebaUi(estado = EstadoAtencion.EN_ATENCION), onMarcarAtendido = { veces++ })

        composeRule.onNodeWithText(confirmar).assertDoesNotExist()
        composeRule.onNodeWithText("Marcar como atendido").performScrollTo().assertIsEnabled().performClick()

        assertEquals(1, veces)
    }

    @Test
    fun enUnEventoYaAtendidoLasAccionesQuedanDeshabilitadas() {
        mostrar(eventoDePruebaUi(estado = EstadoAtencion.ATENDIDA))

        composeRule.onNodeWithText(confirmar).performScrollTo().assertIsNotEnabled()
        composeRule.onNodeWithText("Falsa Alarma").performScrollTo().assertIsNotEnabled()
    }

    @Test
    fun mientrasSeEnviaUnaAccionLosBotonesQuedanDeshabilitados() {
        mostrar(eventoDePruebaUi(), enviando = true)

        composeRule.onNodeWithText(confirmar).performScrollTo().assertIsNotEnabled()
        composeRule.onNodeWithText("Falsa Alarma").performScrollTo().assertIsNotEnabled()
    }

    @Test
    fun elRolDeSeguimientoNoVeLasAcciones() {
        mostrar(eventoDePruebaUi(), puedeRegistrarAcciones = false)

        composeRule.onNodeWithText(confirmar).assertDoesNotExist()
        composeRule.onNodeWithText("Falsa Alarma").assertDoesNotExist()
        composeRule.onNodeWithText("HISTORIAL DE ACCIONES").performScrollTo().assertIsDisplayed()
    }

    @Test
    fun siFallaUnaAccionSeVeElBannerDeError() {
        mostrar(
            eventoDePruebaUi(),
            errorAccion = "Sin conexión. Revisa tu red e inténtalo de nuevo."
        )

        composeRule
            .onNodeWithText("Sin conexión. Revisa tu red e inténtalo de nuevo.")
            .assertIsDisplayed()
        composeRule.onNodeWithText("Entendido").assertIsDisplayed()
    }
}
