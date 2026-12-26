# Kanban del proyecto App Unificada UAE

Estados: `Backlog` -> `Por hacer` -> `En progreso` -> `En revisión` -> `Hecho`. Regla de asignación en Trello: el primer integrante es **Responsable**, los intermedios colaboran y el último es **Revisor**.

---

## Resumen de avance ya completado en `main`

| ID | Actividad | Responsable → Revisor | Estado |
|---|---|---|---|
| F0-01 | Confirmar usuarios y roles iniciales de la universidad | Cristian (CRYXZ) → Carlos | Hecho |
| F0-05 | Crear datos ficticios de prueba | Carlos → Cristian (CRYXZ) | Hecho |
| F1-01 | Proyecto Flutter y navegación base | Donovan → Camila | Hecho |
| F1-02 | API REST Java (Spring Boot) y configuración por entorno | Cristian (CRYXZ) → Enrique (Kike) | Hecho |
| F1-03 | Migraciones de identidad, roles y permisos | Enrique (Kike) → Cristian (CRYXZ) | Hecho |
| F1-05 | Tema visual basado en Figma y rediseño campus | Camila → Donovan | Hecho |
| F1-07 | Migración de esquema y conexión TLS a PostgreSQL/Supabase | Cristian (CRYXZ) → Enrique (Kike) | Hecho |
| F2-01 | Login, sesión expirada, almacenamiento seguro y revocación | Cristian (CRYXZ) → Donovan | Hecho ([detalle](modules/f2-01-sesion.md)) |
| F2-02 | Inicio por rol con KPIs reales (promedio, asistencia) y próximas entregas | Donovan → Camila | Hecho |
| F2-04 | Tareas con entrega de texto y calificaciones estimadas del alumno en BD | Donovan, Cristian (CRYXZ) → Carlos | Hecho *(captura docente pendiente para v1.1)* |
| F2-05 | Historial de asistencia alumno y pase de lista docente conectado a BD | Cristian (CRYXZ), Donovan → Carlos | Hecho |

### Con pendientes menores / en proceso (del tablero anterior)

| ID | Actividad | Responsable → Revisor | Estado |
|---|---|---|---|
| F0-02 | Confirmar las 4 rutas, paradas y responsables de transporte | Enrique (Kike) → Carlos | En progreso *(faltan 4 checks institucionales)* |
| F0-04 | Confirmar tarifas oficiales y reglas de pagos/constancias | Cristian (CRYXZ) → Carlos | Bloqueado *(espera negociación con UAE)* |
| F2-03 | Horarios por carrera y grupo conectados a API | Donovan, Cristian (CRYXZ) → Carlos | En revisión *(probar Turismo, ITI y docente + grupos Alfa)* |

---

## Calendario oficial de lanzamiento (26 dic 2026 – 29 ene 2027)

### Bloque 1 · Despliegue Nube + Desarrollo Alfa *(26 dic – 30 dic 2026)*

| ID | Actividad | Responsable → Revisor | Fecha límite | Estado |
|---|---|---|---|---|
| F7-01 | `Dockerfile`, perfil nube (CORS HTTPS, cabeceras de seguridad, healthcheck, limpieza de sesiones) y `LoginRateLimiter` para Wi-Fi escolar | Cristian (CRYXZ) → Enrique (Kike) | 27 dic | En revisión |
| F7-02 | Desplegar API Java en Cloud Run / Render conectada a Supabase (`sslmode=verify-full`) | Cristian (CRYXZ), Enrique (Kike) → Donovan | 28 dic | Por hacer |
| F7-03 | CI/CD en GitHub Actions + build APK firmado y publicación en GitHub Releases *(completa F1-06)* | Cristian (CRYXZ) → Donovan | 29 dic | En revisión |
| F7-04 | Desplegar Flutter Web en Cloudflare Pages / GitHub Pages apuntando a la API HTTPS | Donovan → Cristian (CRYXZ) | 29 dic | Por hacer |
| F7-05 | Pulir etiquetas de pantallas "Próximamente" / prototipo y acceso a formulario de feedback Alfa | Camila, Donovan → Carlos | 30 dic | Por hacer |
| F7-06 | Cargar carreras/grupos Alfa (`database/12_dml_carreras_alfa_postgres.sql`), horarios y accesos de los 5 grupos piloto | Enrique (Kike), Cristian (CRYXZ) → Carlos | 30 dic | En progreso |
| F7-07 | Iniciar trámites de Google Play / Apple Developer y publicar Política de Privacidad | Cristian (CRYXZ), Camila → Carlos | 30 dic | Por hacer |

### Bloque 2 · QA Alfa *(2 ene – 6 ene 2027)*

| ID | Actividad | Responsable → Revisor | Fecha límite | Estado |
|---|---|---|---|---|
| C-01 | Crear y ejecutar catálogo de casos de prueba | Carlos → Cristian (CRYXZ) | 4 ene | Por hacer |
| C-02 | Probar inicio de sesión, expiración y revocación en nube | Carlos → Cristian (CRYXZ) | 4 ene | Por hacer |
| C-03 | Probar aislamiento de datos y permisos entre los 5 grupos Alfa | Carlos → Cristian (CRYXZ) | 4 ene | Por hacer |
| F8-01 | QA integral del APK en Android reales (Wi-Fi y datos) y Web en iPhone/PC | Carlos, Donovan → Camila | 5 ene | Por hacer |
| F8-02 | Corregir bugs bloqueantes y tiempos de respuesta detectados en QA Alfa | Cristian (CRYXZ), Donovan, Enrique (Kike) → Carlos | 6 ene | Por hacer |

### Bloque 3 · Simulacro de entrega *(7 ene 2027)*

| ID | Actividad | Responsable → Revisor | Fecha límite | Estado |
|---|---|---|---|---|
| F8-03 | Junta de congelación (`code freeze`) y publicación del release `v0.2.0-alpha` | Todo el equipo | 7 ene | Por hacer |
| F8-04 | Preparar QR de descarga, guía rápida (1 hoja) y formulario de feedback Alfa | Camila → Carlos | 7 ene | Por hacer |

### Bloque 4 · Lanzamiento Alfa App UAE *(11 ene 2027)*

| ID | Actividad | Responsable → Revisor | Fecha límite | Estado |
|---|---|---|---|---|
| F9-01 | Liberar `v0.2.0-alpha` a Arquitectura 7, Pedagogía 5, ITI 5, Psicología 1 y Turismo 5 con soporte en sitio | Todo el equipo | 11 ene | Por hacer |
| F9-02 | Seguimiento presencial en UAE a cotización del Invernadero y permisos de luz/agua | Coordinación / Cristian (CRYXZ) | 11 ene | Por hacer |
| F9-03 | Iniciar negociaciones formales con Gestión Académica, Cafeterías Arriba/Abajo y Transporte | Cristian (CRYXZ), Camila, Enrique (Kike) → Carlos | 11 ene | Por hacer |

### Bloque 5 · Ajustes Alfa *(18 ene – 20 ene 2027)*

| ID | Actividad | Responsable → Revisor | Fecha límite | Estado |
|---|---|---|---|---|
| F9-04 | Recolectar feedback final de testers Alfa *(prioridad Arquitectura 7.º antes del 20 ene)* | Camila, Carlos → Cristian (CRYXZ) | 19 ene | Por hacer |
| F9-05 | Aplicar correcciones Alfa y conectar a BD los módulos priorizados para `v1.0.0` | Donovan, Enrique (Kike), Cristian (CRYXZ) → Camila | 20 ene | Por hacer |

### Bloque 6 · Puesta en marcha + Cierre de negociaciones *(21 ene – 23 ene 2027)*

| ID | Actividad | Responsable → Revisor | Fecha límite | Estado |
|---|---|---|---|---|
| F10-01 | Cerrar acuerdos de Cafeterías/Transporte y cargar datos oficiales de toda la UAE | Cristian (CRYXZ), Enrique (Kike), Camila → Carlos | 22 ene | Por hacer |
| F10-02 | Capacitar operadores (cafeterías, transporte, gestión) y entregar cuentas reales | Camila, Carlos → Cristian (CRYXZ) | 23 ene | Por hacer |
| F10-03 | Enviar compilación `v1.0.0` a revisión en Google Play y App Store / TestFlight | Cristian (CRYXZ), Donovan → Camila | 23 ene | Por hacer |

### Bloque 7 · Migración a Producción + Ensayo General *(24 ene 2027)*

| ID | Actividad | Responsable → Revisor | Fecha límite | Estado |
|---|---|---|---|---|
| F10-04 | Escalar infraestructura (`Supabase Pro` + servidor sin suspensión Cloud Run / Render Starter / Railway) | Cristian (CRYXZ) → Enrique (Kike) | 24 ene | Por hacer |
| F10-05 | Compilar `v1.0.0` final, probar QR masivo simultáneo y grabar videos de respaldo | Todo el equipo | 24 ene | Por hacer |

### Bloque 8 · Presentación Final + Lanzamiento Total *(25 ene – 29 ene 2027)*

| ID | Actividad | Responsable → Revisor | Fecha límite | Estado |
|---|---|---|---|---|
| C-04 | Entregar manual de instalación actualizado a `v1.0.0` | Carlos → Camila | 25 ene | Por hacer |
| C-05 | Entregar manual de usuario actualizado a `v1.0.0` | Carlos → Camila | 25 ene | Por hacer |
| F10-06 | Presentación final, capacitación en vivo y apertura total de App UAE a toda la universidad | Todo el equipo | 25 ene | Por hacer |
| F10-07 | Guardia de soporte técnico y monitoreo de incidencias en la semana de lanzamiento | Todo el equipo | 29 ene | Por hacer |

---

## Priorización de módulos funcionales (`v1.0.0` vs. `v1.1`)

- **Candidatos a BD real para `v1.0.0` (11 – 23 ene):** `F6-01` (Avisos oficiales), `F6-02` (Votaciones CCE), `F3-01` y `F3-02` (Rutas y confirmación 12:00 p. m.) y `F4-02` (Pedidos cafetería si se cierra acuerdo operativo).
- **Post-lanzamiento (`v1.1`):** `F3-03` (GPS físico en vivo en autobuses), captura docente de calificaciones/tareas y pasarela bancaria real para `F5-01`/`F5-02` (en `v1.0.0` permanecen como prototipos etiquetados).

## Cómo mover una tarjeta

Una tarjeta debe incluir objetivo, responsable, revisora, dependencias, criterios de aceptación y evidencia esperada. No se mueve a `En revisión` sin pruebas; no se mueve a `Hecho` sin revisión.
