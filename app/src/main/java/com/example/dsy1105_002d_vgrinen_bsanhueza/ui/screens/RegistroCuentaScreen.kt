package com.example.dsy1105_002d_vgrinen_bsanhueza.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.PersonOutline
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material.icons.outlined.VisibilityOff
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.BotonCircular
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.BotonPrincipal
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.CampoGuardian
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.MarcaInsercode
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.theme.paleta
import com.example.dsy1105_002d_vgrinen_bsanhueza.viewmodel.RegistroCuentaViewModel

// "Crear cuenta" con el estilo del login del mockup: usuario, contraseña y confirmación.
// Las cuentas nuevas entran como Operador.
@Composable
fun RegistroCuentaScreen(
    navController: NavController,
    viewModel: RegistroCuentaViewModel
) {
    val estado by viewModel.estado.collectAsState()
    val errores by viewModel.errores.collectAsState()
    val guardando by viewModel.guardando.collectAsState()

    var mostrarClave by rememberSaveable { mutableStateOf(false) }
    var mostrarConfirmacion by rememberSaveable { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(paleta.fondo)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp, vertical = 28.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(14.dp)) {
            BotonCircular(Icons.AutoMirrored.Outlined.ArrowBack, "Volver", { navController.popBackStack() })
            MarcaInsercode()
        }

        InsigniaAccesoSeguro(texto = "Registro seguro", modifier = Modifier.padding(top = 8.dp))

        Column {
            Text(
                text = "Crea tu\ncuenta",
                fontSize = 38.sp,
                lineHeight = 42.sp,
                fontWeight = FontWeight.Bold,
                color = paleta.texto,
                modifier = Modifier.semantics { heading() }
            )
            Text(
                text = "Regístrate para ingresar a tu turno",
                fontSize = 17.sp,
                color = paleta.textoSecundario,
                modifier = Modifier.padding(top = 10.dp)
            )
        }

        CampoGuardian(
            rotulo = "Usuario",
            valor = estado.username,
            onCambio = viewModel::onUsernameChange,
            icono = Icons.Outlined.PersonOutline,
            placeholder = "guardia-sur",
            error = errores.username,
            ayuda = "Letras, números y guiones simples.",
            teclado = KeyboardOptions(imeAction = ImeAction.Next),
            modifier = Modifier.padding(top = 8.dp)
        )

        CampoGuardian(
            rotulo = "Contraseña",
            valor = estado.clave,
            onCambio = viewModel::onClaveChange,
            icono = Icons.Outlined.Lock,
            error = errores.clave,
            ayuda = "Mínimo ${RegistroCuentaViewModel.LARGO_MINIMO_CLAVE} caracteres.",
            transformacion = if (mostrarClave) VisualTransformation.None else PasswordVisualTransformation(),
            teclado = KeyboardOptions(keyboardType = KeyboardType.Password, imeAction = ImeAction.Next),
            final = {
                IconButton(onClick = { mostrarClave = !mostrarClave }) {
                    Icon(
                        if (mostrarClave) Icons.Outlined.VisibilityOff else Icons.Outlined.Visibility,
                        contentDescription = if (mostrarClave) "Ocultar contraseña" else "Mostrar contraseña",
                        tint = paleta.textoSecundario
                    )
                }
            }
        )

        CampoGuardian(
            rotulo = "Confirmar contraseña",
            valor = estado.confirmarClave,
            onCambio = viewModel::onConfirmarClaveChange,
            icono = Icons.Outlined.Lock,
            error = errores.confirmarClave,
            transformacion = if (mostrarConfirmacion) VisualTransformation.None else PasswordVisualTransformation(),
            teclado = KeyboardOptions(keyboardType = KeyboardType.Password, imeAction = ImeAction.Done),
            final = {
                IconButton(onClick = { mostrarConfirmacion = !mostrarConfirmacion }) {
                    Icon(
                        if (mostrarConfirmacion) Icons.Outlined.VisibilityOff else Icons.Outlined.Visibility,
                        contentDescription = if (mostrarConfirmacion) "Ocultar confirmación" else "Mostrar confirmación",
                        tint = paleta.textoSecundario
                    )
                }
            }
        )

        BotonPrincipal(
            texto = if (guardando) "Creando cuenta..." else "Crear cuenta",
            onClick = {
                viewModel.registrar {
                    // Avisa al login que la cuenta se creó y vuelve a él
                    navController.previousBackStackEntry?.savedStateHandle?.set("cuenta_creada", true)
                    navController.popBackStack()
                }
            },
            enabled = !guardando,
            iconoFinal = Icons.AutoMirrored.Filled.ArrowForward,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp)
        )
        Text(
            text = "Las cuentas nuevas ingresan con el perfil Operador",
            color = paleta.textoSecundario,
            fontSize = 13.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )

        Text(
            text = buildAnnotatedString {
                withStyle(SpanStyle(color = paleta.textoSecundario)) { append("¿Ya tienes cuenta? ") }
                withStyle(SpanStyle(color = paleta.azulClaro, fontWeight = FontWeight.SemiBold)) {
                    append("Inicia sesión")
                }
            },
            fontSize = 16.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .clickable(role = Role.Button) { navController.popBackStack() }
                .padding(vertical = 12.dp)
        )
    }
}
