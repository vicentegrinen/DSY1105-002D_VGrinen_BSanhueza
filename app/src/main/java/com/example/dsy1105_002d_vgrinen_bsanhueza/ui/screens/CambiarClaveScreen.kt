package com.example.dsy1105_002d_vgrinen_bsanhueza.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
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
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.BarraSuperiorGuardian
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.BotonPrincipal
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.TarjetaGuardian
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.TextoSecundarioTarjeta
import com.example.dsy1105_002d_vgrinen_bsanhueza.viewmodel.RegistroCuentaViewModel

// "Cambiar contraseña" (Perfil > Seguridad). Simulado: valida y confirma, pero no guarda nada.
@Composable
fun CambiarClaveScreen(onVolver: () -> Unit) {
    var actual by rememberSaveable { mutableStateOf("") }
    var nueva by rememberSaveable { mutableStateOf("") }
    var confirmacion by rememberSaveable { mutableStateOf("") }
    var intento by rememberSaveable { mutableStateOf(false) }
    var listo by rememberSaveable { mutableStateOf(false) }

    val minimo = RegistroCuentaViewModel.LARGO_MINIMO_CLAVE
    val errorActual = if (intento && actual.isEmpty()) "Campo obligatorio" else null
    val errorNueva = when {
        !intento -> null
        nueva.isEmpty() -> "Campo obligatorio"
        nueva.length < minimo -> "Mínimo $minimo caracteres"
        else -> null
    }
    val errorConfirmacion = when {
        !intento -> null
        confirmacion.isEmpty() -> "Confirma la nueva contraseña"
        confirmacion != nueva -> "Las contraseñas no coinciden"
        else -> null
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        BarraSuperiorGuardian(titulo = "Cambiar contraseña", onVolver = onVolver)

        Column(
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            if (listo) {
                TarjetaGuardian {
                    TextoSecundarioTarjeta(
                        "Contraseña actualizada (simulado: aún no se guarda en la cuenta)."
                    )
                }
                BotonPrincipal(texto = "Volver", onClick = onVolver, modifier = Modifier.fillMaxWidth())
                return@Column
            }

            CampoClave("Contraseña actual", actual, { actual = it }, errorActual)
            CampoClave("Nueva contraseña", nueva, { nueva = it }, errorNueva)
            CampoClave("Confirmar nueva contraseña", confirmacion, { confirmacion = it }, errorConfirmacion)

            BotonPrincipal(
                texto = "Guardar",
                onClick = {
                    intento = true
                    val valido = actual.isNotEmpty() && nueva.length >= minimo && confirmacion == nueva
                    if (valido) listo = true
                },
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Composable
private fun CampoClave(
    etiqueta: String,
    valor: String,
    onCambio: (String) -> Unit,
    error: String?
) {
    OutlinedTextField(
        value = valor,
        onValueChange = onCambio,
        label = { Text(etiqueta) },
        singleLine = true,
        shape = RoundedCornerShape(10.dp),
        visualTransformation = PasswordVisualTransformation(),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
        isError = error != null,
        supportingText = { error?.let { Text(it) } },
        modifier = Modifier.fillMaxWidth()
    )
}
