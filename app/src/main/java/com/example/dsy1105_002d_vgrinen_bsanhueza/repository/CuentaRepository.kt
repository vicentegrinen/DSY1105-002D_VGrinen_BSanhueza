package com.example.dsy1105_002d_vgrinen_bsanhueza.repository

import com.example.dsy1105_002d_vgrinen_bsanhueza.data.CuentaDao
import com.example.dsy1105_002d_vgrinen_bsanhueza.data.CuentaEntity
import com.example.dsy1105_002d_vgrinen_bsanhueza.data.Seguridad
import java.util.Date

class CuentaRepository(private val dao: CuentaDao) {

    suspend fun usernameExiste(username: String): Boolean =
        dao.buscarPorUsername(username.trim()) != null

    suspend fun registrar(username: String, clave: String) {
        val salt = Seguridad.generarSalt()
        dao.insertar(
            CuentaEntity(
                username = username.trim(),
                claveHash = Seguridad.hash(clave, salt),
                salt = salt,
                fechaRegistro = Date()
            )
        )
    }

    // Devuelve la cuenta si el usuario existe y la clave coincide; si no, null
    suspend fun autenticar(usuario: String, clave: String): CuentaEntity? {
        val cuenta = dao.buscarPorUsername(usuario.trim()) ?: return null
        return if (Seguridad.hash(clave, cuenta.salt) == cuenta.claveHash) cuenta else null
    }
}
