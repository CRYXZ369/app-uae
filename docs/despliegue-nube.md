# Guía de despliegue en la nube y publicación Alfa (`v0.2.0-alpha`)

Esta guía describe cómo publicar la **API REST Java**, la **app Android (`.apk`)** y la **versión Web** con HTTPS y seguridad de producción sin depender de AWS Amplify.

---

## 1. Desplegar la API Java (`services/api-java`)

El repositorio incluye un [`Dockerfile`](../services/api-java/Dockerfile) multi-stage (JDK 17, usuario no-root, healthcheck en `/api/v1/health`) y un blueprint [`render.yaml`](../render.yaml).

### Variables de entorno requeridas

| Variable | Ejemplo / Valor | Descripción |
|---|---|---|
| `DB_URL` | `jdbc:postgresql://<POOLER_HOST>:5432/postgres?sslmode=verify-full` | URL del Session pooler de Supabase (obligatorio `sslmode=verify-full`) |
| `DB_USER` | `postgres.<PROJECT_REF>` | Usuario de conexión |
| `DB_PASSWORD` | *(secreto)* | Contraseña de la base de datos |
| `DB_CA_CERT_BASE64` | *(salida de `base64 -w0 ~/.postgresql/root.crt`)* | Certificado CA de Supabase para validar TLS en el contenedor |
| `ALLOWED_WEB_ORIGINS` | `https://app-uae.pages.dev` | Orígenes HTTPS exactos permitidos (separados por comas, sin `/` final ni `*`) |
| `SERVER_ADDRESS` | `0.0.0.0` | Interfaz de escucha dentro del contenedor |
| `DB_POOL_MAX` | `5` | Máximo de conexiones HikariCP (recomendado en plan gratuito) |

### Opción A — Render (rápida usando `render.yaml`)

1. Entra a Render → **New → Blueprint** y conecta el repositorio `CRYXZ369/app-uae`.
2. Render detectará `render.yaml` (`rootDir: services/api-java`, `healthCheckPath: /api/v1/health`).
3. Completa los valores secretos (`DB_URL`, `DB_USER`, `DB_PASSWORD`, `DB_CA_CERT_BASE64`, `ALLOWED_WEB_ORIGINS`).
4. Verifica que `GET https://<TU_SERVICIO>.onrender.com/api/v1/health` responda `{"status":"UP"}`.

> En el plan gratuito de Render el servicio se duerme tras 15 min de inactividad (~30–50 s en despertar). Para el lanzamiento total (`24 ene`), escala a **Starter** (sin suspensión).

### Opción B — Google Cloud Run (capa gratuita con Docker)

```sh
gcloud run deploy app-uae-api \
  --source services/api-java \
  --region us-central1 \
  --allow-unauthenticated \
  --set-env-vars "SERVER_ADDRESS=0.0.0.0,DB_POOL_MAX=5,ALLOWED_WEB_ORIGINS=https://app-uae.pages.dev"
```

Configura `DB_URL`, `DB_USER`, `DB_PASSWORD` y `DB_CA_CERT_BASE64` como **Secret Manager** o variables de entorno en la consola de Cloud Run (nunca en la línea de comandos compartida ni en Git).

---

## 2. Configurar GitHub Actions para APK y Releases (`v0.2.0-alpha`)

En GitHub → **Settings → Secrets and variables → Actions**:

### Variable de repositorio (`Variables`)
- `PROD_API_BASE_URL`: URL HTTPS pública de tu API (ejemplo: `https://app-uae-api.onrender.com`, sin barra final).

### Secrets de firma Android (`Secrets`) — recomendado antes de distribuir
Genera un keystore oficial una sola vez en tu equipo (nunca lo subas a Git):

```sh
keytool -genkey -v -keystore upload-keystore.jks -keyalg RSA -keysize 2048 -validity 10000 -alias upload
base64 -w0 upload-keystore.jks
```

Crea estos 4 secrets en GitHub:
- `ANDROID_KEYSTORE_BASE64`
- `ANDROID_KEYSTORE_PASSWORD`
- `ANDROID_KEY_ALIAS` (`upload`)
- `ANDROID_KEY_PASSWORD`

### Publicar una versión

```sh
git tag v0.2.0-alpha
git push origin v0.2.0-alpha
```

El workflow [`.github/workflows/release.yml`](../.github/workflows/release.yml) ejecutará pruebas, compilará el APK firmado y lo publicará automáticamente en **GitHub Releases**.

---

## 3. Desplegar Flutter Web en Cloudflare Pages (iPhone / PC)

1. Entra a Cloudflare Pages → **Create a project → Connect to Git**.
2. Selecciona el repositorio `CRYXZ369/app-uae`.
3. O configura con compilación directa usando el artefacto `build/web/` generado por `release.yml` o desde Cloudflare con:
   - **Root directory:** `apps/mobile`
   - **Build output directory:** `build/web`
   - **Build command:** `flutter build web --release --dart-define=API_BASE_URL=$PROD_API_BASE_URL`
4. Asegúrate de agregar la URL final `https://<tu-sitio>.pages.dev` en `ALLOWED_WEB_ORIGINS` de la API Java.

---

## 4. Aplicar datos base de los 5 grupos Alfa en Supabase

Después de verificar que las migraciones `01` a `11` estén aplicadas en la base de desarrollo/Alfa, ejecuta en el SQL Editor de Supabase:

- [`database/12_dml_carreras_alfa_postgres.sql`](../database/12_dml_carreras_alfa_postgres.sql)

Esta migración es repetible (`ON CONFLICT DO UPDATE`) y asegura las carreras y grupos base de **Arquitectura 7**, **Pedagogía 5**, **ITI 5**, **Psicología 1** y **Turismo 5** bajo el periodo `ALFA-2027` sin crear contraseñas ni datos personales reales.
