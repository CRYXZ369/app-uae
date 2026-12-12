<div align="center">

# App Unificada UAE

**La plataforma móvil institucional de la Universidad Albert Einstein**  
Vida académica, transporte, cafeterías, pagos y comunidad universitaria en un solo lugar.

![Flutter](https://img.shields.io/badge/Flutter-3.x-02569B?style=for-the-badge&logo=flutter&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.5-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-Supabase-3ECF8E?style=for-the-badge&logo=supabase&logoColor=white)
![Estado](https://img.shields.io/badge/Estado-MVP_Funcional-214B78?style=for-the-badge)

[Descarga e instalación](#-descarga-e-instalación) · [Qué incluye](#-qué-puedes-hacer-en-la-app) · [Arquitectura](#%EF%B8%8F-arquitectura-y-tecnologías) · [Ejecución local](#-inicio-rápido-para-desarrolladores) · [Documentación](#-documentación-y-operación-del-equipo)

<br />

<img width="1160" alt="Vista previa de App Unificada UAE" src="https://github.com/user-attachments/assets/cb15fe27-3762-4d6c-aa9f-eb5941be2265" />

</div>

---

Proyecto colaborativo de 5.º semestre de **Ingeniería en Tecnologías de la Información** de la **Universidad Albert Einstein**. Su objetivo es ofrecer una *mochila digital universitaria* para estudiantes, docentes, trabajadores, directivos y áreas administrativas: un único espacio seguro donde cada perfil accede a la información y herramientas que necesita.

---

## 📲 Descarga e instalación

> [!NOTE]
> El proyecto se encuentra en transición de **MVP validado** hacia su primera versión instalable de producción. Los paquetes de descarga directa se publicarán aquí para que cualquier integrante de la comunidad pueda instalar la aplicación en segundos.

| Plataforma | Disponibilidad | Cómo obtenerla |
| :--- | :--- | :--- |
| **Android (`.apk`)** | 🔜 Próximamente | Descarga directa desde [GitHub Releases](https://github.com/CRYXZ369/app-uae/releases) |
| **iOS (iPhone)** | 🗓️ En planeación | Distribución futura mediante TestFlight / App Store |
| **Web (Navegador)** | ✅ Disponible para demos | Ejecución local o en red Wi-Fi mediante [`./iniciar-stand.sh`](iniciar-stand.sh) |

### Cómo instalarla en Android *(cuando esté publicado el APK)*

1. Abre la sección de **[GitHub Releases](https://github.com/CRYXZ369/app-uae/releases)** y descarga el archivo `app-uae-latest.apk`.
2. Toca el archivo descargado en tu teléfono y acepta la instalación.
3. Inicia sesión con tu correo institucional `@uae.edu.mx`.

---

## ✨ ¿Qué puedes hacer en la app?

La experiencia se adapta automáticamente según el rol de la cuenta (estudiante, docente, trabajador, directivo, administración escolar, gestión académica, rectoría, CCE, cafetería o soporte técnico).

| Módulo | Funcionalidades principales | Estado actual |
| :--- | :--- | :--- |
| **Identidad y perfiles por rol** | Acceso con correo institucional, sesiones seguras con expiración y menús dinámicos por rol | ✅ Conectado a API + PostgreSQL |
| **Inicio personalizado** | Promedio general estimado, asistencia, insignia de carrera/semestre, accesos rápidos y próximas entregas | ✅ Conectado a API + PostgreSQL |
| **Módulo académico** | Materias, horarios por carrera y grupo, tareas con entregas de texto, calificaciones estimadas y pase de lista docente | ✅ Conectado a API + PostgreSQL |
| **Transporte universitario** | Cuatro rutas configurables, paradas, seguimiento esquemático simulado y confirmación de salida de las 12:00 p. m. | 🟡 Prototipo interactivo |
| **Cafeterías y Descuentos** | Selector de Cafetería Arriba / Abajo, carrito de demostración y catálogo de descuentos estudiantiles (Figma, GitHub, Spotify, YouTube, Microsoft 365) | 🟡 Prototipo interactivo |
| **Pagos y Constancias** | Estado de cuenta de mensualidades, simulación de pago con comprobante demo y barra de progreso de constancias | 🟡 Prototipo interactivo |
| **Comunidad y CCE** | Avisos oficiales filtrables por categoría y votaciones estudiantiles con una respuesta por usuario | 🟡 Prototipo interactivo |

> [!IMPORTANT]
> La información de rutas, montos, horarios y políticas mostrada en el MVP es ilustrativa y debe validarse con la universidad antes de considerarse oficial.

---

## 🏗️ Arquitectura y tecnologías

La aplicación utiliza un monorepo de tres capas donde la **API REST Java** centraliza la seguridad, la validación de permisos y la conexión con **PostgreSQL (Supabase)**; la app móvil nunca consulta la base de datos directamente.

```mermaid
flowchart LR
    Mobile["App Móvil / Web (Flutter)"] -->|"HTTPS / REST JSON"| API["API REST (Java 17 · Spring Boot)"]
    API -->|"JDBC + TLS"| DB[("PostgreSQL (Supabase)")]
```

| Carpeta / Archivo | Responsabilidad | Referencia |
| :--- | :--- | :--- |
| `apps/mobile/` | Aplicación Flutter para Android, iOS y vista web | [Guía móvil](apps/mobile/README.md) |
| `services/api-java/` | API REST Spring Boot (identidad, permisos y consultas académicas) | [Guía de la API](services/api-java/README.md) |
| `database/` | Esquemas, migraciones PostgreSQL/Supabase, datos demo y pruebas SQL | [Ver migraciones](#-base-de-datos-y-guías-técnicas) |
| `docs/` | Arquitectura, alcance del MVP, roles, kanban y operación del equipo | [Ver documentos](#-documentación-y-operación-del-equipo) |
| `iniciar-presentacion.sh` | Arranque en 1 terminal para presentar en tu equipo local (`127.0.0.1:8081`) | [Script local](iniciar-presentacion.sh) |
| `iniciar-stand.sh` | Arranque optimizado en modo release para compartir por Wi-Fi/Hotspot | [Script stand](iniciar-stand.sh) |
| `services/desktop-legacy/backend-java/` | Cliente Java Swing/JDBC legado (solo referencia; sin nuevas funciones) | — |
| `hardware-bomba/` | Prototipo físico independiente basado en ESP32 | [Guía de hardware](hardware-bomba/README.md) |

---

## 🚀 Inicio rápido para desarrolladores

### Requisitos previos

- **Flutter SDK** (`^3.14.0` / stable 3.50.0)
- **JDK 17** y **Maven**
- Acceso a **PostgreSQL / Supabase** con el archivo `services/api-java/.env` configurado a partir de `services/api-java/.env.example`

### Clonar y ejecutar en local

```sh
git clone https://github.com/CRYXZ369/app-uae.git
cd app-uae
```

**Opción 1 — Presentación en tu equipo (1 sola terminal):**

```sh
./iniciar-presentacion.sh
```

> Abre `http://127.0.0.1:8081` en tu navegador y usa `F12` + `Ctrl + Shift + M` para activar la vista móvil.

**Opción 2 — Modo Stand / varios dispositivos por Wi-Fi o Hotspot (build release rápido):**

```sh
./iniciar-stand.sh
```

> Detecta automáticamente tu IP local, levanta la API en el puerto `8080`, compila Flutter en modo `--release` y sirve la aplicación en `http://<TU_IP>:8081` para probar desde teléfonos y computadoras al mismo tiempo.

---

### Base de datos y guías técnicas

<details>
<summary>⚙️ Ejecución manual en 2 terminales (API + Flutter)</summary>

**Terminal 1 — API Java (puerto `8080`):**

```sh
set -a && source services/api-java/.env && set +a && export DEV_WEB_ORIGINS=http://127.0.0.1:8081,http://localhost:8081 && (cd services/api-java && mvn spring-boot:run)
```

**Terminal 2 — Flutter Web (puerto `8081`):**

```sh
(cd apps/mobile && flutter run -d web-server --web-hostname=127.0.0.1 --web-port=8081 --dart-define=API_BASE_URL=http://127.0.0.1:8080)
```

Para más opciones de depuración, pruebas en teléfonos físicos y variables de entorno, consulta [apps/mobile/README.md](apps/mobile/README.md) y [services/api-java/README.md](services/api-java/README.md).

</details>

<details>
<summary>🗄️ Base de datos PostgreSQL / Supabase (orden de migraciones)</summary>

Supabase utiliza PostgreSQL. Para una instalación nueva o para completar el esquema existente, aplica en este orden desde el SQL Editor de Supabase o con `psql`:

1. [`database/01_ddl_app_unificada_uae_postgres.sql`](database/01_ddl_app_unificada_uae_postgres.sql)
2. [`database/02_ddl_compatibilidad_supabase.sql`](database/02_ddl_compatibilidad_supabase.sql) — conserva `clave`, `codigo_grupo` y `semestre`, y mantiene sus alias sincronizados con el modelo de la app.
3. [`database/03_ddl_academico_postgres.sql`](database/03_ddl_academico_postgres.sql)
4. [`database/04_dml_academico_demo_postgres.sql`](database/04_dml_academico_demo_postgres.sql)
5. [`database/05_ddl_tareas_academicas_postgres.sql`](database/05_ddl_tareas_academicas_postgres.sql)
6. [`database/06_dml_tareas_demo_postgres.sql`](database/06_dml_tareas_demo_postgres.sql)
7. [`database/07_ddl_calificaciones_academicas_postgres.sql`](database/07_ddl_calificaciones_academicas_postgres.sql)
8. [`database/08_dml_calificaciones_demo_postgres.sql`](database/08_dml_calificaciones_demo_postgres.sql)
9. [`database/09_ddl_sesiones_identidad_postgres.sql`](database/09_ddl_sesiones_identidad_postgres.sql)
10. [`database/10_ddl_asistencia_academica_postgres.sql`](database/10_ddl_asistencia_academica_postgres.sql)
11. [`database/11_dml_asistencia_demo_postgres.sql`](database/11_dml_asistencia_demo_postgres.sql)

Las migraciones son acumulativas; no edites las ya aplicadas. `02`, `04`, `08` y `09` son repetibles. Usa una base de desarrollo y conserva un respaldo antes de aplicarlas. Si `database/07_ddl_sesiones_identidad_postgres.sql` ya se aplicó en una base, no vuelvas a ejecutarla; `09` es su versión idempotente con numeración consolidada.

[`database/01_ddl_app_unificada_uae.sql`](database/01_ddl_app_unificada_uae.sql) es el esquema histórico de MySQL y se conserva únicamente como referencia del prototipo anterior. Los datos de desarrollo deben adaptarse a PostgreSQL antes de ejecutarse. No uses credenciales de administrador ni publiques claves de Supabase.

</details>

<details>
<summary>🖥️ Cliente legado Java Swing (solo referencia histórica)</summary>

Requisitos: JDK 17, Maven, PostgreSQL/Supabase accesible y entorno gráfico. Este cliente solo conserva el prototipo anterior durante la migración; **no se debe agregar funcionalidad nueva allí**:

```sh
cd services/desktop-legacy/backend-java
mvn package dependency:copy-dependencies
export DB_URL='jdbc:postgresql://HOST:5432/postgres?sslmode=require'
export DB_USER='su_usuario'
read -rs -p 'Contraseña de base de datos: ' DB_PASSWORD; echo
export DB_PASSWORD
java -cp 'target/classes:target/dependency/*' mx.edu.uae.app.view.LoginFrame
```

Java lee las variables del entorno y **no carga archivos `.env` automáticamente**. Nunca publiques credenciales ni contraseñas en texto plano.

</details>

---

## 📚 Documentación y operación del equipo

| Documento | Contenido |
| :--- | :--- |
| [00 · Justificación del proyecto](docs/00-justificacion-del-proyecto.md) | Propósito y razones detrás de cada decisión tecnológica |
| [01 · Arquitectura del repositorio](docs/01-arquitectura-repositorio.md) | Capas, módulos previstos y convenciones de código |
| [02 · Módulos y MVP](docs/02-modulos-y-mvp.md) | Alcance funcional del producto y fases posteriores |
| [03 · Guía del equipo](docs/03-guia-del-equipo.md) | Flujo de trabajo en Git, ramas y revisiones |
| [Kanban del proyecto](docs/kanban.md) | Seguimiento de tareas, responsables y estados |
| [Roles y permisos](docs/roles-y-permisos.md) | Matriz de accesos por tipo de usuario |
| [Sincronización del equipo](docs/sincronizacion-equipo.md) | Acuerdos operativos y coordinación |

- **Tablero externo:** [Kanban en Trello](https://trello.com/invite/b/6abfddaef626f8ca41f4136f/ATTI8765e7c5599da8e4c2f78df7b85e6d88D89035AB/mi-tablero-de-trello)
- **Archivos compartidos:** [Carpeta compartida en Google Drive](https://drive.google.com/drive/folders/1JWi4O-No4db1N4jgEwp1JrdOCgdOGl7k?usp=sharing)

---

## 🛡️ Reglas importantes y contribución

- No subir contraseñas, tokens, datos reales de alumnos ni archivos `.env`.
- Toda funcionalidad debe tener responsable, criterios de aceptación y prueba.
- Los cambios de base de datos se agregan como migración nueva; no se edita una migración ya compartida.
- El backend es la autoridad para permisos, pagos, votos y estados; Flutter nunca debe confiar solo en validaciones visuales.
- Los datos de transporte en tiempo real son informativos y no sustituyen los canales oficiales.

Para colaborar, revisa la asignación de trabajo, flujo de ramas y criterios de revisión en [docs/03-guia-del-equipo.md](docs/03-guia-del-equipo.md) y el trabajo priorizado en [docs/kanban.md](docs/kanban.md).

---

<div align="center">

Desarrollado por estudiantes de **Ingeniería en Tecnologías de la Información (5.º Semestre)** · **Universidad Albert Einstein**

</div>
