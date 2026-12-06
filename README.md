# Fit Gods — Backend API

API REST desarrollada con **Java 17** y **Spring Boot** para la autenticación de usuarios y la gestión de rutinas, ejercicios y progreso físico de la aplicación **Fit Gods**, persistida en **MySQL**.

---

## Stack tecnológico

- **Lenguaje:** Java 17
- **Framework:** Spring Boot (Spring Web, Spring Data JPA, Spring Security, JWT)
- **Base de datos:** MySQL
- **Build tool:** Maven (`./mvnw` / `mvn`)
- **Despliegue:** Railway (servicio de aplicación + base de datos MySQL)

---

## Estructura del proyecto

```text
.
├── src/
│   ├── main/
│   │   ├── java/com/example/fit_gods_springboot/
│   │   └── resources/
│   │       └── application.properties
│   └── test/
├── pom.xml
├── mvnw
└── README.md
```

---

## Instalación y ejecución en local

### 1. Requisitos previos

- **JDK 17** instalado y configurado en `PATH` (`java -version`).
- **MySQL Server** corriendo en local (o acceso a una instancia MySQL).
- **Maven** o el wrapper incluido (`./mvnw`).

### 2. Clonar el repositorio

```bash
git clone <URL_DE_TU_REPOSITORIO_BACKEND>
cd <CARPETA_DEL_BACKEND>
```

### 3. Crear la base de datos local en MySQL

Conéctate a MySQL y crea la base de datos:

```sql
CREATE DATABASE IF NOT EXISTS fit_gods_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

### 4. Configurar variables de entorno en local

El archivo `src/main/resources/application.properties` lee las credenciales de base de datos y el secreto JWT desde variables de entorno:

- `SPRING_DATASOURCE_URL` — ejemplo: `jdbc:mysql://localhost:3306/fit_gods_db?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true`
- `SPRING_DATASOURCE_USERNAME` — ejemplo: `root`
- `SPRING_DATASOURCE_PASSWORD` — contraseña de tu MySQL local
- `JWT_SECRET` — clave secreta larga (mínimo 32 caracteres) para firmar tokens JWT
- `JWT_EXPIRATION_MS` — opcional, tiempo de expiración del token en milisegundos (por defecto `86400000` = 24 horas)
- `SPRING_JPA_HIBERNATE_DDL_AUTO` — opcional (`update` en desarrollo)
- `PORT` — opcional (por defecto `8080`)

Ejemplo de arranque desde terminal (macOS/Linux):

```bash
export SPRING_DATASOURCE_URL="jdbc:mysql://localhost:3306/fit_gods_db?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true"
export SPRING_DATASOURCE_USERNAME="root"
export SPRING_DATASOURCE_PASSWORD="tu_password_local"
export JWT_SECRET="clave_super_secreta_de_mas_de_32_caracteres_para_dev"

./mvnw spring-boot:run
```

La API quedará disponible en `http://localhost:8080`.

---

## Despliegue en Railway con base de datos MySQL

### 1. Crear proyecto y agregar MySQL en Railway

1. Crea un nuevo proyecto en **Railway**.
2. Agrega un servicio de **MySQL** dentro del mismo proyecto (`+ Create` -> `Database` -> `MySQL`).
3. Espera a que el servicio de MySQL esté activo (`Online`).

### 2. Conectar el repositorio del backend

1. En el mismo proyecto de Railway, agrega un nuevo servicio desde tu repositorio de GitHub (`+ Create` -> `GitHub Repo`) y selecciona el repositorio del backend.
2. Verifica que el **Root Directory** apunte a la carpeta donde está `pom.xml` (si el backend está en la raíz, déjalo vacío).

### 3. Configurar variables de entorno en el servicio Spring Boot

En el servicio de la API en Railway, ve a **Variables** y define:

| Variable | Valor / Referencia en Railway |
| :--- | :--- |
| `SPRING_DATASOURCE_URL` | JDBC apuntando al host, puerto y base de datos de MySQL en Railway (incluyendo parámetros como `?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true`) |
| `SPRING_DATASOURCE_USERNAME` | `${{MySQL.MYSQLUSER}}` o el usuario de MySQL generado por Railway \vert{} \vert{} `SPRING_DATASOURCE_PASSWORD` \vert{} `${{MySQL.MYSQLPASSWORD}}` o la contraseña generada por Railway |
| `JWT_SECRET` | Clave secreta segura de al menos 32 caracteres para producción |
| `JWT_EXPIRATION_MS` | `86400000` |
| `SPRING_JPA_HIBERNATE_DDL_AUTO` | `update` |

> Nota: Spring Boot toma automáticamente `PORT` si Railway inyecta esa variable en el entorno. Si el servicio de MySQL está en la misma red privada de Railway, usa el host interno (`mysql.railway.internal` o la variable de host correspondiente) para evitar tráfico innecesario por red pública.

### 4. Generar dominio público y verificar el despliegue

1. En el servicio del backend en Railway, ve a **Settings -> Networking -> Generate Domain** para obtener la URL pública (por ejemplo, `https://fit-gods-auth-production.up.railway.app`).
2. Haz push a la rama principal (`main`) para disparar el build con Maven y el arranque de Spring Boot.
3. Revisa los **Deploy Logs** para confirmar que no hay errores de conexión a MySQL ni variables faltantes.
4. Configura esa URL pública (con `https://` y sin `/` al final) en la variable `VITE_API_URL` del frontend en Vercel y redespliega el frontend.

---

## CORS y seguridad

- Asegúrate de que `SecurityConfig` permita el origen de producción del frontend en Vercel (y dominios preview de `*.vercel.app` si aplica) junto con los métodos (`GET`, `POST`, `PUT`, `PATCH`, `DELETE`, `OPTIONS`) y encabezados (`Authorization`, `Content-Type`).
- Nunca subas contraseñas reales, cadenas de conexión de producción ni tu `JWT_SECRET` al repositorio.
