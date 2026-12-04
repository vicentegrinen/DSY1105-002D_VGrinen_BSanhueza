# Comparativa: mockup vs. app

La app replica el mockup **1 a 1**: tema oscuro azul marino, marca INSERCODE, mismos textos, tarjetas, íconos y barra inferior (*Inicio · Cámaras · Eventos · Alertas · Perfil*). La lógica, los roles y la API simulada de la app se mantienen, y el registro pide solo usuario, contraseña y confirmación.

Las capturas de la app son del emulador (Android 16, ingresando como `operador@guardian.test`). Los datos son los **simulados** de la app, por eso los nombres y los números no son los del mockup (por ejemplo, 7 cámaras en lugar de 12). Lo marcado como *simulado* se puede usar en pantalla, pero todavía no guarda ni envía nada.

## Resumen

| Pantalla del mockup | En la app | Paridad |
|---|---|---|
| Login | `LoginScreen` | 1 a 1 (rótulo del usuario adaptado, ver abajo) |
| *(no está en el mockup)* Registro | `RegistroCuentaScreen` | Mismo estilo que el login |
| Inicio | `InicioScreen` | 1 a 1 |
| Alerta crítica | `DetalleEventoScreen` (+ lista `AlertasScreen`) | 1 a 1, más el historial de acciones al final |
| Cámara en vivo | `DetalleCamaraScreen` (+ grilla `CamarasScreen`) | 1 a 1 |
| Historial | `EventosScreen` | 1 a 1 |
| Mi perfil | `PerfilGuardianScreen` | 1 a 1 |

**Barra inferior:** igual a la del mockup para el Operador. El Supervisor ve *Panel* en lugar de *Inicio* y el Administrador solo *Usuarios* y *Perfil*, porque los roles de la app se mantienen. La pestaña *Alertas* muestra el número de alertas activas, como la campana del mockup.

**Modo oscuro:** la app parte en oscuro, como el mockup. El interruptor *Modo oscuro* de Perfil funciona de verdad (cambia a un tema claro y se recuerda al cerrar la app).

---

## Login

<table><tr><th>Mockup</th><th>App</th></tr><tr>
<td><img src="mockup-login.jpg" width="260"></td>
<td><img src="app-login.jpg" width="260"></td>
</tr></table>

- **Igual al mockup:** marca INSERCODE con "● LIVE", insignia *Acceso Seguro*, "Bienvenido de vuelta", campos con rótulo e ícono, ojo para mostrar la contraseña, *Recordarme*, *¿Olvidaste tu contraseña?*, *Ingresar al sistema* con flecha, *O continuar con* Google y Apple, *¿No tienes cuenta? Crear cuenta* y la píldora de cifrado.
- **Diferencia:** el rótulo dice *Usuario o correo electrónico* (el mockup dice solo *Correo electrónico*), porque las cuentas nuevas se crean con nombre de usuario.
- **Simulado:** *¿Olvidaste tu contraseña?* muestra un aviso con los usuarios de prueba.
- **Ojo:** "Protegido con encriptación de extremo a extremo" es texto del mockup. La app no cifra de extremo a extremo; solo guarda las contraseñas como hash con sal.

## Registro (requisito, no está en el mockup)

<table><tr><th>App</th></tr><tr>
<td><img src="app-registro.jpg" width="260"></td>
</tr></table>

- Mismo diseño que el login. Pide **solo Usuario, Contraseña y Confirmar contraseña**.
- Valida que las contraseñas coincidan ("Las contraseñas no coinciden"), que la contraseña tenga al menos 6 caracteres y que el usuario no exista. La cuenta entra como Operador.

## Inicio

<table><tr><th>Mockup</th><th>App</th></tr><tr>
<td><img src="mockup-inicio.jpg" width="260"></td>
<td><img src="app-inicio.jpg" width="260"></td>
</tr></table>

- **Igual al mockup:** avatar con iniciales y punto verde, "Hola, …", "● Turno Activo • Zona Sur", campana con contador, píldora *EN LÍNEA*, tarjeta *Estado General* (TOTAL / ACTIVAS / ATENCIÓN, capacidad operativa, sincronización), *Cámaras Asignadas* con REC/OFFLINE, HD, reloj y señal, *Eventos en vivo* con tipo (CRÍTICA, ALERTA, EVENTO), *Ver historial completo*, *Protocolo Activo • Nivel 2* y el botón flotante *Reportar Incidencia*.
- **Con datos de la app:** el saludo usa el usuario de la sesión, los números salen de las cámaras simuladas (ATENCIÓN = sin señal) y los relojes de las cámaras avanzan en vivo.

## Alerta crítica

<table><tr><th>Mockup</th><th>App</th><th>App (más abajo)</th></tr><tr>
<td><img src="mockup-alerta.jpg" width="220"></td>
<td><img src="app-detalle-alerta.jpg" width="220"></td>
<td><img src="app-detalle-alerta-2.jpg" width="220"></td>
</tr></table>

- **Igual al mockup:** encabezado "Alerta Crítica" con "● CRÍTICO" y "Hace N min", tarjeta roja con lugar, fecha y *Confianza IA*, video de 10 s, mapa del sector, *Detalles del evento* (tipo, zona, cámara, duración), *Acciones requeridas* (*Confirmar Alerta - Enviar a Central*, *Falsa Alarma*, *Reportar Incidencia con foto*, *Llamar a Central*), *Protocolo Insercode* y *Tiempo de respuesta*.
- **Funciona con la API simulada:** *Confirmar Alerta* deja la alerta en atención y lo registra; luego el botón rojo pasa a *Marcar como atendido*. *Falsa Alarma* la cierra como falsa alarma. *Reportar Incidencia con foto* abre el formulario.
- **Agregado:** el *Historial de acciones* al final (quién, qué y cuándo), que ya tenía la app. El Supervisor ve la alerta sin botones de acción.
- **Simulado:** video, mapa, *Confianza IA*, tipo y duración (se derivan del evento), la llamada a Central y la cuenta regresiva de 2 minutos (no escala sola).
- La pestaña *Alertas* (que el mockup no dibuja) lista las alertas activas con las tarjetas del historial y abre esta pantalla.

## Cámara en vivo

<table><tr><th>Mockup</th><th>App</th><th>App (más abajo)</th></tr><tr>
<td><img src="mockup-camara.jpg" width="220"></td>
<td><img src="app-camara.jpg" width="220"></td>
<td><img src="app-camara-2.jpg" width="220"></td>
</tr></table>

- **Igual al mockup:** encabezado con "● EN VIVO • HD", "● REC" y menú, visor nocturno verde con fecha y "INSERCODE CAM-…", "IR • AUTO", esquinas de encuadre, "LIVE", franja "REC 00:14:37 · H.265 • 25FPS", controles *FOTO · PARAR · HABLAR · LUZ · FULL* y *Estado del dispositivo* (Estado, Señal con barras, Grabación "Nube + Local").
- **Simulado:** el visor es un dibujo, no video. Los controles cambian el estado de la pantalla y el tiempo de grabación avanza.
- **Diferencia:** la barra inferior de esta lámina del mockup dice *Accesos* en lugar de *Eventos*; la app usa la misma barra en todas las pantallas.
- La pestaña *Cámaras* (que el mockup no dibuja) muestra todas las cámaras con la tarjeta de *Cámaras Asignadas*.

## Historial

<table><tr><th>Mockup</th><th>App</th></tr><tr>
<td><img src="mockup-eventos.jpg" width="260"></td>
<td><img src="app-eventos.jpg" width="260"></td>
</tr></table>

- **Igual al mockup:** "Historial" con "● Turno actual • fecha • 14:00 - 22:00", botones de búsqueda y filtros, resumen HOY / CRÍTICAS / PENDIENTE con *Progreso de turno*, pestañas *Todos · Alertas · Eventos · Accesos*, buscador, filtros *Hoy · Ayer · Cámara 01 · Perímetro · ● Críticas*, grupos por hora, tarjetas con barra de color, estado y miniatura de cámara, "Confirmada • Evidencia guardada", *Fin del turno anterior* y *Exportar reporte de turno · PDF*.
- **Funciona:** pestañas, búsqueda y filtros filtran de verdad. El progreso del turno se calcula con la hora actual.
- **Simulado:** la exportación a PDF.

## Mi perfil

<table><tr><th>Mockup</th><th>App</th><th>App (más abajo)</th></tr><tr>
<td><img src="mockup-perfil.jpg" width="220"></td>
<td><img src="app-perfil.jpg" width="220"></td>
<td><img src="app-perfil-2.jpg" width="220"></td>
</tr></table>

- **Igual al mockup:** "Mi Perfil" con engranaje, avatar, "Nombre — Guardián", correo, *Correo verificado*, *Guardián • Zona Sur*, *Turno Activo*, resumen (turno, cámaras asignadas, alertas resueltas), *MI CUENTA*, *SEGURIDAD*, *APP*, *Cerrar Sesión* y "Insercode v1.2.0 • Protegido".
- **Con datos de la app:** cámaras asignadas y alertas resueltas salen de los datos simulados. Cada opción abre su pantalla (cámaras, historial, credencial, cambiar contraseña, sesiones, ayuda y términos).
- **Funciona:** *Modo oscuro*. **Simulado:** verificación en 2 pasos, notificaciones push y alertas críticas (no se guardan), y cambiar contraseña (valida pero no guarda).
- **Agregado:** el engranaje abre *Herramientas*, con las herramientas de prueba (simular sin conexión, notificación de prueba) y los módulos de las guías anteriores, que no están en el mockup.
