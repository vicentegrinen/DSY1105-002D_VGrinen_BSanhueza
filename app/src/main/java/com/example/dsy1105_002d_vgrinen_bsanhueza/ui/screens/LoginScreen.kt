package com.example.dsy1105_002d_vgrinen_bsanhueza.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.outlined.Check
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.MailOutline
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material.icons.outlined.VisibilityOff
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.dsy1105_002d_vgrinen_bsanhueza.navegation.Rutas
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.BotonesSociales
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.CampoGuardian
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.MarcaInsercode
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.Pildora
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.PuntoEstado
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.Rotulo
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.theme.paleta
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.theme.tenue
import com.example.dsy1105_002d_vgrinen_bsanhueza.viewmodel.LoginViewModel

// Login del mockup: marca INSERCODE, "Bienvenido de vuelta", campos con rótulo,
// Recordarme, ingreso con Google/Apple y "Crear cuenta".
@Composable
fun LoginScreen(
    navController: NavController,
    viewModel: LoginViewModel,
    cuentaCreada: Boolean = false,
    onMensajeVisto: () -> Unit = {}
) {
    val estado by viewModel.estado.collectAsState()
    var mostrarClave by rememberSaveable { mutableStateOf(false) }
    var mostrarRecuperar by rememberSaveable { mutableStateOf(false) }

    val irAlInicio = {
        // Tras el login se entra a la pantalla de inicio del rol y se quita el login de la pila
        navController.navigate(Rutas.inicioPara(viewModel.estado.value.rol)) {
            popUpTo("login") { inclusive = true }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(paleta.fondo)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp, vertical = 28.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Marca y estado "LIVE"
        Row(verticalAlignment = Alignment.CenterVertically) {
            MarcaInsercode(modifier = Modifier.weight(1f))
            PuntoEstado(paleta.verde)
            Text("  LIVE", color = paleta.textoSecundario, fontSize = 13.sp, letterSpacing = 1.sp)
        }

        InsigniaAccesoSeguro(modifier = Modifier.padding(top = 8.dp))

        Column {
            Text(
                text = "Bienvenido\nde vuelta",
                fontSize = 38.sp,
                lineHeight = 42.sp,
                fontWeight = FontWeight.Bold,
                color = paleta.texto,
                modifier = Modifier.semantics { heading() }
            )
            Text(
                text = "Ingresa a tu turno de monitoreo",
                fontSize = 17.sp,
                color = paleta.textoSecundario,
                modifier = Modifier.padding(top = 10.dp)
            )
        }

        // Aviso al volver desde "Crear cuenta"
        if (cuentaCreada) {
            Text(
                text = "Cuenta creada. Ya puedes iniciar sesión.",
                color = paleta.verde,
                fontSize = 14.sp
            )
        }

        CampoGuardian(
            rotulo = "Usuario o correo electrónico",
            valor = estado.correo,
            onCambio = viewModel::onCorreoChange,
            icono = Icons.Outlined.MailOutline,
            placeholder = "guardian@insercode.cl",
            error = estado.errores.correo,
            teclado = KeyboardOptions(keyboardType = KeyboardType.Email),
            modifier = Modifier.padding(top = 8.dp)
        )

        CampoGuardian(
            rotulo = "Contraseña",
            valor = estado.clave,
            onCambio = viewModel::onClaveChange,
            icono = Icons.Outlined.Lock,
            placeholder = "••••••••••••",
            error = estado.errores.clave,
            transformacion = if (mostrarClave) VisualTransformation.None else PasswordVisualTransformation(),
            teclado = KeyboardOptions(keyboardType = KeyboardType.Password),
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

        // "Recordarme" y "¿Olvidaste tu contraseña?"
        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .weight(1f)
                    .toggleable(
                        value = estado.recordarme,
                        role = Role.Checkbox,
                        onValueChange = viewModel::onRecordarmeChange
                    )
            ) {
                Checkbox(
                    checked = estado.recordarme,
                    onCheckedChange = null,
                    colors = CheckboxDefaults.colors(
                        checkedColor = paleta.azul,
                        uncheckedColor = paleta.textoSecundario,
                        checkmarkColor = Color.White
                    )
                )
                Text("Recordarme", color = paleta.texto, fontSize = 16.sp, modifier = Modifier.padding(start = 10.dp))
            }
            TextButton(onClick = { mostrarRecuperar = true }) {
                Text("¿Olvidaste tu contraseña?", color = paleta.azulClaro, fontSize = 15.sp)
            }
        }

        // Error de credenciales incorrectas
        estado.errores.general?.let {
            Text(text = it, color = paleta.rojo, fontSize = 14.sp)
        }

        // "Ingresar al sistema" con la flecha en un círculo
        Button(
            onClick = {
                onMensajeVisto()
                viewModel.iniciarSesion { irAlInicio() }
            },
            shape = RoundedCornerShape(22.dp),
            colors = ButtonDefaults.buttonColors(containerColor = paleta.azul, contentColor = Color.White),
            modifier = Modifier
                .fillMaxWidth()
                .height(64.dp)
        ) {
            Text("Ingresar al sistema", fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .padding(start = 14.dp)
                    .size(36.dp)
                    .background(Color.White.tenue(0.18f), CircleShape)
            ) {
                Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, modifier = Modifier.size(20.dp))
            }
        }
        Text(
            text = "Tus permisos se cargarán automáticamente según tu perfil",
            color = paleta.textoSecundario,
            fontSize = 13.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )

        // "O CONTINUAR CON"
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp),
            modifier = Modifier.padding(top = 12.dp)
        ) {
            HorizontalDivider(color = paleta.borde, modifier = Modifier.weight(1f))
            Rotulo("O continuar con", tamano = 12.sp)
            HorizontalDivider(color = paleta.borde, modifier = Modifier.weight(1f))
        }
        BotonesSociales(
            onExito = { resultado ->
                onMensajeVisto()
                viewModel.iniciarSesionSocial(resultado.correo)
                irAlInicio()
            },
            textoGoogle = "Google",
            textoApple = "Apple",
            enFila = true
        )

        // "¿No tienes cuenta? Crear cuenta"
        Text(
            text = buildAnnotatedString {
                withStyle(SpanStyle(color = paleta.textoSecundario)) { append("¿No tienes cuenta? ") }
                withStyle(SpanStyle(color = paleta.azulClaro, fontWeight = FontWeight.SemiBold)) {
                    append("Crear cuenta")
                }
            },
            fontSize = 16.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 12.dp)
                .clickable(role = Role.Button) { navController.navigate("crear_cuenta") }
                .padding(vertical = 10.dp)
        )

        Pildora(
            texto = "Protegido con encriptación de extremo a extremo",
            icono = Icons.Outlined.Lock,
            color = paleta.borde,
            relleno = Color.Transparent,
            colorTexto = paleta.textoSecundario,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
        Spacer(Modifier.height(8.dp))
    }

    // Recuperación simulada: todavía no hay backend que envíe instrucciones
    if (mostrarRecuperar) {
        AlertDialog(
            onDismissRequest = { mostrarRecuperar = false },
            containerColor = paleta.superficie,
            titleContentColor = paleta.texto,
            textContentColor = paleta.textoSecundario,
            title = { Text("Recuperar contraseña") },
            text = {
                Text(
                    "Esta opción es una demostración: en la versión final se enviarán instrucciones " +
                        "a tu supervisor o al correo registrado.\n\nUsuarios de prueba: " +
                        "admin@guardian.test, supervisor@guardian.test y operador@guardian.test, " +
                        "con la contraseña 123456."
                )
            },
            confirmButton = {
                TextButton(onClick = { mostrarRecuperar = false }) { Text("Entendido", color = paleta.azulClaro) }
            }
        )
    }
}

// Insignia del mockup: candado verde, "Acceso Seguro" y una marca azul
@Composable
internal fun InsigniaAccesoSeguro(modifier: Modifier = Modifier, texto: String = "Acceso Seguro") {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        modifier = modifier
            .background(paleta.superficie, RoundedCornerShape(50))
            .border(1.dp, paleta.borde, RoundedCornerShape(50))
            .padding(start = 8.dp, end = 10.dp, top = 8.dp, bottom = 8.dp)
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(36.dp)
                .background(paleta.verde.tenue(0.15f), CircleShape)
        ) {
            Icon(Icons.Outlined.Lock, contentDescription = null, tint = paleta.verde, modifier = Modifier.size(20.dp))
        }
        Text(texto, color = paleta.texto, fontSize = 16.sp, fontWeight = FontWeight.Medium)
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(28.dp)
                .background(paleta.azul.tenue(0.2f), CircleShape)
        ) {
            Icon(Icons.Outlined.Check, contentDescription = null, tint = paleta.azulClaro, modifier = Modifier.size(16.dp))
        }
    }
}
