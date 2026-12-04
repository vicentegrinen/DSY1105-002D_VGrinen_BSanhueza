package com.example.dsy1105_002d_vgrinen_bsanhueza.viewmodel

import android.database.sqlite.SQLiteConstraintException
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.dsy1105_002d_vgrinen_bsanhueza.model.CuentaErrores
import com.example.dsy1105_002d_vgrinen_bsanhueza.model.CuentaUiState
import com.example.dsy1105_002d_vgrinen_bsanhueza.repository.CuentaRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

// "Crear cuenta": pide solo usuario, contraseña y confirmación de contraseña.
class RegistroCuentaViewModel(
    private val repo: CuentaRepository
) : ViewModel() {

    private val _estado = MutableStateFlow(CuentaUiState())
    val estado: StateFlow<CuentaUiState> = _estado.asStateFlow()

    private val _errores = MutableStateFlow(CuentaErrores())
    val errores: StateFlow<CuentaErrores> = _errores.asStateFlow()

    private val _guardando = MutableStateFlow(false)
    val guardando: StateFlow<Boolean> = _guardando.asStateFlow()

    // Igual que en el login: si el campo ya tiene error, se revalida mientras el usuario escribe
    fun onUsernameChange(valor: String) {
        _estado.update { it.copy(username = valor) }
        if (_errores.value.username != null) {
            _errores.update { it.copy(username = validarUsername(valor)) }
        }
    }

    fun onClaveChange(valor: String) {
        _estado.update { it.copy(clave = valor) }
        _errores.update {
            it.copy(
                clave = if (it.clave != null) validarClave(valor) else null,
                confirmarClave = if (it.confirmarClave != null)
                    validarConfirmacion(valor, _estado.value.confirmarClave) else null
            )
        }
    }

    fun onConfirmarClaveChange(valor: String) {
        _estado.update { it.copy(confirmarClave = valor) }
        if (_errores.value.confirmarClave != null) {
            _errores.update { it.copy(confirmarClave = validarConfirmacion(_estado.value.clave, valor)) }
        }
    }

    // Valida el formulario; si es válido y el usuario no existe, guarda en Room y llama onExito
    fun registrar(onExito: () -> Unit) {
        if (_guardando.value) return
        val s = _estado.value

        val errores = CuentaErrores(
            username = validarUsername(s.username),
            clave = validarClave(s.clave),
            confirmarClave = validarConfirmacion(s.clave, s.confirmarClave)
        )
        _errores.value = errores
        if (errores != CuentaErrores()) return

        viewModelScope.launch {
            _guardando.value = true
            try {
                if (repo.usernameExiste(s.username)) {
                    _errores.value = CuentaErrores(username = "Ese nombre de usuario ya está en uso")
                    return@launch
                }
                repo.registrar(s.username, s.clave)
                _estado.value = CuentaUiState()
                _errores.value = CuentaErrores()
                onExito()
            } catch (e: SQLiteConstraintException) {
                _errores.value = CuentaErrores(username = "Ese nombre de usuario ya está en uso")
            } finally {
                _guardando.value = false
            }
        }
    }

    // ---------- Reglas de validación (devuelven el mensaje de error o null si es válido) ----------

    // Solo letras y números, con guiones simples; no puede empezar ni terminar con guion
    private fun validarUsername(valor: String): String? = when {
        valor.isBlank() -> "Campo obligatorio"
        !REGEX_USERNAME.matches(valor.trim()) ->
            "Solo letras, números y guiones simples; no puede empezar ni terminar con guion"
        else -> null
    }

    // Validación básica: obligatoria y de al menos 6 caracteres
    private fun validarClave(valor: String): String? = when {
        valor.isEmpty() -> "Campo obligatorio"
        valor.length < LARGO_MINIMO_CLAVE -> "Mínimo $LARGO_MINIMO_CLAVE caracteres"
        else -> null
    }

    private fun validarConfirmacion(clave: String, confirmacion: String): String? = when {
        confirmacion.isEmpty() -> "Confirma tu contraseña"
        confirmacion != clave -> "Las contraseñas no coinciden"
        else -> null
    }

    companion object {
        const val LARGO_MINIMO_CLAVE = 6
        private val REGEX_USERNAME = Regex("^[A-Za-z0-9]+(-[A-Za-z0-9]+)*$")
    }
}

class RegistroCuentaViewModelFactory(
    private val repo: CuentaRepository
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T =
        RegistroCuentaViewModel(repo) as T
}
