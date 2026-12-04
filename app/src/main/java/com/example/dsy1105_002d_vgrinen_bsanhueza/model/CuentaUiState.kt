package com.example.dsy1105_002d_vgrinen_bsanhueza.model

// Estado del formulario "Crear cuenta": usuario, contraseña y su confirmación
data class CuentaUiState(
    val username: String = "",
    val clave: String = "",
    val confirmarClave: String = ""
)
