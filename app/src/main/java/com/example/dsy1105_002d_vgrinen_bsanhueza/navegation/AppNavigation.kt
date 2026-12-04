package com.example.dsy1105_002d_vgrinen_bsanhueza.navegation

import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.FormatListBulleted
import androidx.compose.material.icons.outlined.Dashboard
import androidx.compose.material.icons.outlined.Group
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.NotificationsNone
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Videocam
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.dsy1105_002d_vgrinen_bsanhueza.model.LoginUiState
import com.example.dsy1105_002d_vgrinen_bsanhueza.model.Seccion
import com.example.dsy1105_002d_vgrinen_bsanhueza.model.puedeRegistrarAcciones
import com.example.dsy1105_002d_vgrinen_bsanhueza.model.secciones
import com.example.dsy1105_002d_vgrinen_bsanhueza.repository.CamaraRepository
import com.example.dsy1105_002d_vgrinen_bsanhueza.repository.CuentaRepository
import com.example.dsy1105_002d_vgrinen_bsanhueza.repository.EventoRepository
import com.example.dsy1105_002d_vgrinen_bsanhueza.repository.UsuarioPruebaRepository
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.BarraInferiorGuardian
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.components.PestanaGuardian
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.screens.AlertasScreen
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.screens.BienvenidaScreen
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.screens.CambiarClaveScreen
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.screens.CamarasScreen
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.screens.DetalleCamaraScreen
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.screens.DetalleEventoScreen
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.screens.EventosScreen
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.screens.HerramientasScreen
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.screens.InformacionScreen
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.screens.alertasActivas
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.screens.datosDe
import com.example.dsy1105_002d_vgrinen_bsanhueza.model.EstadoAtencion
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.screens.InicioScreen
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.screens.ListadoOfflineScreen
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.screens.LoginScreen
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.screens.PanelScreen
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.screens.PantallaPrincipal
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.screens.PerfilGuardianScreen
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.screens.PerfilScreen
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.screens.RegistroCuentaScreen
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.screens.RegistroIntegralScreen
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.screens.ReportarIncidenciaScreen
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.screens.ResumenScreen
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.screens.TemaInformacion
import com.example.dsy1105_002d_vgrinen_bsanhueza.ui.screens.UsuariosScreen
import com.example.dsy1105_002d_vgrinen_bsanhueza.viewmodel.CamarasViewModel
import com.example.dsy1105_002d_vgrinen_bsanhueza.viewmodel.CamarasViewModelFactory
import com.example.dsy1105_002d_vgrinen_bsanhueza.viewmodel.DetalleEventoViewModel
import com.example.dsy1105_002d_vgrinen_bsanhueza.viewmodel.DetalleEventoViewModelFactory
import com.example.dsy1105_002d_vgrinen_bsanhueza.viewmodel.EventosViewModel
import com.example.dsy1105_002d_vgrinen_bsanhueza.viewmodel.EventosViewModelFactory
import com.example.dsy1105_002d_vgrinen_bsanhueza.viewmodel.LoginViewModel
import com.example.dsy1105_002d_vgrinen_bsanhueza.viewmodel.LoginViewModelFactory
import com.example.dsy1105_002d_vgrinen_bsanhueza.viewmodel.PanelViewModel
import com.example.dsy1105_002d_vgrinen_bsanhueza.viewmodel.PanelViewModelFactory
import com.example.dsy1105_002d_vgrinen_bsanhueza.viewmodel.RegistroCuentaViewModel
import com.example.dsy1105_002d_vgrinen_bsanhueza.viewmodel.RegistroCuentaViewModelFactory
import com.example.dsy1105_002d_vgrinen_bsanhueza.viewmodel.UsuarioViewModel
import com.example.dsy1105_002d_vgrinen_bsanhueza.viewmodel.UsuariosViewModel
import com.example.dsy1105_002d_vgrinen_bsanhueza.viewmodel.UsuariosViewModelFactory

@Composable
fun AppNavigation(
    usuarioViewModel: UsuarioViewModel,
    cuentaRepository: CuentaRepository,
    eventoRepository: EventoRepository,
    camaraRepository: CamaraRepository,
    usuarioPruebaRepository: UsuarioPruebaRepository,
    modoOscuro: Boolean = true,
    onModoOscuro: (Boolean) -> Unit = {}
) {
    val navController = rememberNavController()

    // Los ViewModels se crean una sola vez y se comparten entre pantallas
    val loginViewModel: LoginViewModel =
        viewModel(factory = LoginViewModelFactory(cuentaRepository))
    val registroCuentaViewModel: RegistroCuentaViewModel =
        viewModel(factory = RegistroCuentaViewModelFactory(cuentaRepository))

    // Modo Guardián: al vivir aquí conservan los últimos datos cargados al cambiar de pestaña
    val panelViewModel: PanelViewModel =
        viewModel(factory = PanelViewModelFactory(eventoRepository))
    // Lista completa de eventos (sin filtro del ViewModel): la usan Inicio, Eventos y Alertas,
    // que filtran en pantalla, y el contador de la pestaña Alertas
    val eventosSinFiltroViewModel: EventosViewModel =
        viewModel(key = "eventos_sin_filtro", factory = EventosViewModelFactory(eventoRepository))
    val camarasViewModel: CamarasViewModel =
        viewModel(factory = CamarasViewModelFactory(camaraRepository))
    val usuariosViewModel: UsuariosViewModel =
        viewModel(factory = UsuariosViewModelFactory(usuarioPruebaRepository))

    val sesionActual by loginViewModel.estado.collectAsState()
    LaunchedEffect(sesionActual.rol) {
        if (sesionActual.rol != null) eventosSinFiltroViewModel.cargar()
    }
    val eventosActuales by eventosSinFiltroViewModel.estado.collectAsState()
    val insigniaAlertas = datosDe(eventosActuales)?.let { alertasActivas(it).size } ?: 0

    CompositionLocalProvider(LocalInsigniaAlertas provides insigniaAlertas) {
    NavHost(
        navController = navController,
        startDestination = "login"
    ) {
        composable("login") { entry ->
            // "cuenta_creada" lo activa RegistroCuentaScreen al terminar el registro
            val cuentaCreada by entry.savedStateHandle
                .getStateFlow("cuenta_creada", false)
                .collectAsState()
            LoginScreen(
                navController = navController,
                viewModel = loginViewModel,
                cuentaCreada = cuentaCreada,
                onMensajeVisto = { entry.savedStateHandle["cuenta_creada"] = false }
            )
        }
        // Registro de usuarios nuevos (se llega desde el login)
        composable("crear_cuenta") {
            RegistroCuentaScreen(
                navController = navController,
                viewModel = registroCuentaViewModel
            )
        }
        // Pantalla anterior al Panel de Modo Guardián: se conserva, pero el login ya no navega a ella
        composable("bienvenida") {
            BienvenidaScreen(navController, loginViewModel)
        }
        // Pantalla de la Guía 12 (estado + DataStore + animaciones)
        composable("modo_especial") {
            PantallaPrincipal()
        }
        // Pantalla de la Guía 13 (cámara y galería)
        composable("perfil") {
            PerfilScreen()
        }
        // Guía 14: módulo integral (UsuarioViewModel compartido entre las 3 pantallas)
        composable("registro") {
            RegistroIntegralScreen(navController, usuarioViewModel)
        }
        composable("resumen") {
            ResumenScreen(navController, usuarioViewModel)
        }
        composable("listado") {
            ListadoOfflineScreen(usuarioViewModel)
        }

        // ---- Modo Guardián: pantallas con barra inferior ----
        // Sin animación entre pestañas para que la barra inferior no parpadee
        composable(
            Rutas.PANEL,
            enterTransition = { EnterTransition.None },
            exitTransition = { ExitTransition.None }
        ) {
            PantallaConBarra(Seccion.PANEL, navController, loginViewModel) { sesion ->
                PanelScreen(
                    viewModel = panelViewModel,
                    correo = sesion.correo.trim(),
                    rol = sesion.rol,
                    onAbrirEvento = { id -> navController.navigate(Rutas.detalleEvento(id)) }
                )
            }
        }
        composable(
            Rutas.EVENTOS,
            enterTransition = { EnterTransition.None },
            exitTransition = { ExitTransition.None }
        ) {
            PantallaConBarra(Seccion.EVENTOS, navController, loginViewModel) {
                EventosScreen(
                    viewModel = eventosSinFiltroViewModel,
                    onAbrirEvento = { id -> navController.navigate(Rutas.detalleEvento(id)) }
                )
            }
        }
        // Detalle de un evento: se llega desde Eventos/Panel/Inicio o desde Alertas.
        // Cada ruta marca su propia pestaña en la barra inferior.
        listOf(
            Rutas.DETALLE_EVENTO to Seccion.EVENTOS,
            Rutas.DETALLE_ALERTA to Seccion.ALERTAS
        ).forEach { (ruta, seccion) ->
            composable(
                ruta,
                enterTransition = { EnterTransition.None },
                exitTransition = { ExitTransition.None }
            ) { entry ->
                val eventoId = entry.arguments?.getString(Rutas.ARG_EVENTO_ID).orEmpty()
                // Este ViewModel vive solo mientras el detalle está abierto
                val detalleViewModel: DetalleEventoViewModel =
                    viewModel(factory = DetalleEventoViewModelFactory(eventoRepository))
                PantallaConBarra(seccion, navController, loginViewModel) { sesion ->
                    DetalleEventoScreen(
                        viewModel = detalleViewModel,
                        eventoId = eventoId,
                        usuario = sesion.correo.trim(),
                        // Solo el Operador registra acciones; el Supervisor ve el evento en modo seguimiento
                        puedeRegistrarAcciones = sesion.rol?.puedeRegistrarAcciones == true,
                        onVolver = { navController.popBackStack() },
                        onReportarIncidencia = { navController.navigate(Rutas.REPORTAR_INCIDENCIA) }
                    )
                }
            }
        }
        composable(
            Rutas.CAMARAS,
            enterTransition = { EnterTransition.None },
            exitTransition = { ExitTransition.None }
        ) {
            PantallaConBarra(Seccion.CAMARAS, navController, loginViewModel) {
                CamarasScreen(
                    viewModel = camarasViewModel,
                    onAbrirCamara = { id -> navController.navigate(Rutas.detalleCamara(id)) }
                )
            }
        }
        // Detalle de una cámara: vista simulada, controles y estado del dispositivo
        composable(
            Rutas.DETALLE_CAMARA,
            enterTransition = { EnterTransition.None },
            exitTransition = { ExitTransition.None }
        ) { entry ->
            val camaraId = entry.arguments?.getString(Rutas.ARG_CAMARA_ID).orEmpty()
            PantallaConBarra(Seccion.CAMARAS, navController, loginViewModel) {
                DetalleCamaraScreen(
                    viewModel = camarasViewModel,
                    camaraId = camaraId,
                    onVolver = { navController.popBackStack() }
                )
            }
        }
        // Inicio del Operador (mockup "Inicio"): resumen del turno
        composable(
            Rutas.INICIO,
            enterTransition = { EnterTransition.None },
            exitTransition = { ExitTransition.None }
        ) {
            PantallaConBarra(Seccion.INICIO, navController, loginViewModel) { sesion ->
                InicioScreen(
                    camarasViewModel = camarasViewModel,
                    eventosViewModel = eventosSinFiltroViewModel,
                    usuario = sesion.correo.trim(),
                    onAbrirCamara = { id -> navController.navigate(Rutas.detalleCamara(id)) },
                    onVerCamaras = { irAPestana(navController, Rutas.CAMARAS, sesion) },
                    onAbrirEvento = { id -> navController.navigate(Rutas.detalleEvento(id)) },
                    onVerEventos = { irAPestana(navController, Rutas.EVENTOS, sesion) },
                    onVerAlertas = { irAPestana(navController, Rutas.ALERTAS, sesion) },
                    onReportarIncidencia = { navController.navigate(Rutas.REPORTAR_INCIDENCIA) }
                )
            }
        }
        // Alertas activas (mockup "Alertas")
        composable(
            Rutas.ALERTAS,
            enterTransition = { EnterTransition.None },
            exitTransition = { ExitTransition.None }
        ) {
            PantallaConBarra(Seccion.ALERTAS, navController, loginViewModel) {
                AlertasScreen(
                    viewModel = eventosSinFiltroViewModel,
                    onAbrirAlerta = { id -> navController.navigate(Rutas.detalleAlerta(id)) },
                    onReportarIncidencia = { navController.navigate(Rutas.REPORTAR_INCIDENCIA) }
                )
            }
        }
        // Formulario simulado de incidencias (se abre desde Inicio y Alertas)
        composable(
            Rutas.REPORTAR_INCIDENCIA,
            enterTransition = { EnterTransition.None },
            exitTransition = { ExitTransition.None }
        ) {
            PantallaConBarra(Seccion.ALERTAS, navController, loginViewModel) {
                ReportarIncidenciaScreen(onVolver = { navController.popBackStack() })
            }
        }
        // Administración de usuarios de prueba: solo la ve el rol Admin
        composable(
            Rutas.USUARIOS,
            enterTransition = { EnterTransition.None },
            exitTransition = { ExitTransition.None }
        ) {
            PantallaConBarra(Seccion.USUARIOS, navController, loginViewModel) { sesion ->
                UsuariosScreen(
                    viewModel = usuariosViewModel,
                    correoSesion = sesion.correo.trim()
                )
            }
        }
        composable(
            Rutas.MI_PERFIL,
            enterTransition = { EnterTransition.None },
            exitTransition = { ExitTransition.None }
        ) {
            PantallaConBarra(Seccion.PERFIL, navController, loginViewModel) { sesion ->
                // Datos del resumen del perfil: cámaras asignadas y alertas resueltas
                LaunchedEffect(Unit) { camarasViewModel.cargar() }
                val camaras by camarasViewModel.estado.collectAsState()
                val hoy = java.time.LocalDate.now().toString()
                PerfilGuardianScreen(
                    correo = sesion.correo.trim(),
                    rol = sesion.rol,
                    onAbrirModulo = { ruta -> navController.navigate(ruta) },
                    // Al quedar sin sesión, PantallaConBarra vuelve al login
                    onCerrarSesion = { loginViewModel.cerrarSesion() },
                    onAbrirPestana = { ruta -> irAPestana(navController, ruta, sesion) },
                    modoOscuro = modoOscuro,
                    onModoOscuro = onModoOscuro,
                    camarasAsignadas = datosDe(camaras)?.size,
                    alertasResueltas = datosDe(eventosActuales)?.count {
                        it.estado == EstadoAtencion.ATENDIDA && it.fechaHora.startsWith(hoy)
                    }
                )
            }
        }
        // Perfil > Seguridad y Perfil > App (pantallas simuladas)
        // Perfil > engranaje: herramientas de prueba y módulos de las guías
        composable(
            Rutas.HERRAMIENTAS,
            enterTransition = { EnterTransition.None },
            exitTransition = { ExitTransition.None }
        ) {
            PantallaConBarra(Seccion.PERFIL, navController, loginViewModel) {
                HerramientasScreen(
                    onAbrirModulo = { ruta -> navController.navigate(ruta) },
                    onVolver = { navController.popBackStack() }
                )
            }
        }
        composable(
            Rutas.CAMBIAR_CLAVE,
            enterTransition = { EnterTransition.None },
            exitTransition = { ExitTransition.None }
        ) {
            PantallaConBarra(Seccion.PERFIL, navController, loginViewModel) {
                CambiarClaveScreen(onVolver = { navController.popBackStack() })
            }
        }
        composable(
            Rutas.INFORMACION,
            enterTransition = { EnterTransition.None },
            exitTransition = { ExitTransition.None }
        ) { entry ->
            val tema = TemaInformacion.desde(entry.arguments?.getString(Rutas.ARG_TEMA))
            PantallaConBarra(Seccion.PERFIL, navController, loginViewModel) {
                InformacionScreen(tema = tema, onVolver = { navController.popBackStack() })
            }
        }
    }
    }
}

// Pestaña de la barra inferior que corresponde a cada sección
private fun pestanaDe(seccion: Seccion, insigniaAlertas: Int): PestanaGuardian = when (seccion) {
    Seccion.INICIO -> PestanaGuardian(Rutas.INICIO, "Inicio", Icons.Outlined.Home)
    Seccion.PANEL -> PestanaGuardian(Rutas.PANEL, "Panel", Icons.Outlined.Dashboard)
    Seccion.CAMARAS -> PestanaGuardian(Rutas.CAMARAS, "Cámaras", Icons.Outlined.Videocam)
    Seccion.EVENTOS -> PestanaGuardian(Rutas.EVENTOS, "Eventos", Icons.AutoMirrored.Outlined.FormatListBulleted)
    Seccion.ALERTAS -> PestanaGuardian(Rutas.ALERTAS, "Alertas", Icons.Outlined.NotificationsNone, insigniaAlertas)
    Seccion.USUARIOS -> PestanaGuardian(Rutas.USUARIOS, "Usuarios", Icons.Outlined.Group)
    Seccion.PERFIL -> PestanaGuardian(Rutas.MI_PERFIL, "Perfil", Icons.Outlined.Person)
}

// Número de alertas activas que muestra la pestaña Alertas
private val LocalInsigniaAlertas = compositionLocalOf { 0 }

// Envuelve una pantalla de Modo Guardián: contenido arriba y barra inferior abajo.
// La barra muestra solo las secciones del rol de la sesión; "seccion" es la que se marca activa.
// Le entrega al contenido la sesión actual.
@Composable
private fun PantallaConBarra(
    seccion: Seccion,
    navController: NavHostController,
    loginViewModel: LoginViewModel,
    contenido: @Composable (sesion: LoginUiState) -> Unit
) {
    val sesion by loginViewModel.estado.collectAsState()
    val rol = sesion.rol

    // Sin sesión (se cerró o el sistema reinició la app): vuelve al login y limpia la pila
    if (rol == null) {
        LaunchedEffect(Unit) {
            navController.navigate(Rutas.LOGIN) {
                popUpTo(navController.graph.id) { inclusive = true }
            }
        }
        return
    }

    val secciones = rol.secciones()
    val inicio = Rutas.inicioPara(rol)

    // El rol no tiene permitida esta sección: se le lleva a su pantalla de inicio
    if (seccion !in secciones) {
        LaunchedEffect(Unit) {
            navController.navigate(inicio) {
                popUpTo(navController.graph.id) { inclusive = true }
            }
        }
        return
    }

    Column(modifier = Modifier.fillMaxSize()) {
        Box(modifier = Modifier.weight(1f)) {
            contenido(sesion)
        }
        BarraInferiorGuardian(
            pestanas = secciones.map { pestanaDe(it, LocalInsigniaAlertas.current) },
            rutaSeleccionada = Rutas.de(seccion),
            onSeleccionar = { ruta -> irAPestana(navController, ruta, sesion) }
        )
    }
}

// Cambia de pestaña como lo hace la barra inferior. La pantalla de inicio del rol
// queda como base: "atrás" vuelve a ella. También la usan los accesos "Ver todas".
private fun irAPestana(navController: NavHostController, ruta: String, sesion: LoginUiState) {
    navController.navigate(ruta) {
        popUpTo(Rutas.inicioPara(sesion.rol))
        launchSingleTop = true
    }
}
