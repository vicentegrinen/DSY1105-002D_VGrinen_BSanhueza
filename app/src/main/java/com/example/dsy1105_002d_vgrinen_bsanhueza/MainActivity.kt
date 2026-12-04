package com.example.dsy1105_002d_vgrinen_bsanhueza

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.dsy1105_002d_vgrinen_bsanhueza.data.AppDatabase
import com.example.dsy1105_002d_vgrinen_bsanhueza.data.GuardianCacheDatabase
import com.example.dsy1105_002d_vgrinen_bsanhueza.data.PreferencesManager
import com.example.dsy1105_002d_vgrinen_bsanhueza.navegation.AppNavigation
import com.example.dsy1105_002d_vgrinen_bsanhueza.remote.RetrofitInstance
import com.example.dsy1105_002d_vgrinen_bsanhueza.repository.CamaraRepository
import com.example.dsy1105_002d_vgrinen_bsanhueza.repository.CuentaRepository
import com.example.dsy1105_002d_vgrinen_bsanhueza.repository.EventoRepository
import com.example.dsy1105_002d_vgrinen_bsanhueza.repository.UsuarioPruebaRepository
import com.example.dsy1105_002d_vgrinen_bsanhueza.repository.UsuarioRepository
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.theme.DSY1105002D_VGrinen_BSanhuezaTheme
import com.example.dsy1105_002d_vgrinen_bsanhueza.viewmodel.UsuarioViewModel
import com.example.dsy1105_002d_vgrinen_bsanhueza.viewmodel.UsuarioViewModelFactory

class MainActivity : ComponentActivity() {

    // Se inicializan en onCreate: base de datos ROOM, DataStore, repositorios y factory
    private lateinit var database: AppDatabase
    private lateinit var preferencesManager: PreferencesManager
    private lateinit var repository: UsuarioRepository
    private lateinit var cuentaRepository: CuentaRepository

    // Modo Guardián (Guía 14): repositorios que consumen la API REST
    private lateinit var eventoRepository: EventoRepository
    private lateinit var camaraRepository: CamaraRepository
    private lateinit var usuarioPruebaRepository: UsuarioPruebaRepository

    private val usuarioViewModel: UsuarioViewModel by viewModels {
        UsuarioViewModelFactory(repository, preferencesManager)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        database = AppDatabase.getDatabase(applicationContext)
        preferencesManager = PreferencesManager(applicationContext)
        repository = UsuarioRepository(database.usuarioDao())
        cuentaRepository = CuentaRepository(database.cuentaDao())
        // La copia local (Room) permite mostrar los últimos datos cuando no hay conexión
        val cacheDao = GuardianCacheDatabase.getDatabase(applicationContext).cacheDao()
        eventoRepository = EventoRepository(RetrofitInstance.api, cacheDao)
        camaraRepository = CamaraRepository(RetrofitInstance.api, cacheDao)
        usuarioPruebaRepository = UsuarioPruebaRepository(RetrofitInstance.api)

        enableEdgeToEdge()
        // "Modo oscuro" (Perfil > App): parte encendido, como el mockup, y se recuerda
        val ajustes = getSharedPreferences(AJUSTES, MODE_PRIVATE)

        setContent {
            var modoOscuro by rememberSaveable {
                mutableStateOf(ajustes.getBoolean(MODO_OSCURO, true))
            }
            // Íconos de la barra de estado legibles sobre el fondo del tema
            LaunchedEffect(modoOscuro) {
                val transparente = android.graphics.Color.TRANSPARENT
                enableEdgeToEdge(
                    statusBarStyle = if (modoOscuro) SystemBarStyle.dark(transparente)
                    else SystemBarStyle.light(transparente, transparente),
                    navigationBarStyle = if (modoOscuro) SystemBarStyle.dark(transparente)
                    else SystemBarStyle.light(transparente, transparente)
                )
            }
            DSY1105002D_VGrinen_BSanhuezaTheme(modoOscuro = modoOscuro) {
                Scaffold { innerPadding ->
                    Box(modifier = Modifier.padding(innerPadding)) {
                        AppNavigation(
                            usuarioViewModel,
                            cuentaRepository,
                            eventoRepository,
                            camaraRepository,
                            usuarioPruebaRepository,
                            modoOscuro = modoOscuro,
                            onModoOscuro = {
                                modoOscuro = it
                                ajustes.edit().putBoolean(MODO_OSCURO, it).apply()
                            }
                        )
                    }
                }
            }
        }
    }

    private companion object {
        const val AJUSTES = "ajustes_app"
        const val MODO_OSCURO = "modo_oscuro"
    }
}
