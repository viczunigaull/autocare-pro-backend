# AutoCare Pro — Backend (Spring Boot + MongoDB)

Backend de la tienda **AutoCare Pro** para la **Evaluación Parcial N° 3 de DSY1104**.
Implementa una API REST con **Spring Boot 4**, **Spring Data MongoDB**, **Spring Security + JWT** y
documentación automática con **Swagger**.

Está basado en el repositorio de ejemplo del profesor (`BackendMongoSitioFull`), extendido para el
caso AutoCare Pro: CRUD de **productos**, **usuarios** y **órdenes**, más autenticación con roles.

---

## 1. Requisitos

- **JDK 17 o superior** (el proyecto compila con `--release 17`; se probó con OpenJDK 25).
- **MongoDB** (se recomienda **MongoDB Atlas** gratuito, sin instalar nada).
- El **Maven Wrapper** incluido descarga Maven automáticamente (no necesitas instalar Maven).

### Instalar el JDK (Windows)

Opciones:
- Descargar **Temurin JDK 17** desde https://adoptium.net y configurar `JAVA_HOME`.
- O usar un JDK ya instalado (por ejemplo, el de Android Studio):
  `C:\Program Files\Android\Android Studio\jbr`.

Para compilar por consola con el JDK de Android Studio:

```powershell
$env:JAVA_HOME = "C:\Program Files\Android\Android Studio\jbr"
```

---

## 2. Configurar MongoDB Atlas (gratis)

> Si clonaste este repositorio, el archivo `application.properties` **no viene incluido** (por seguridad,
> contiene credenciales). Copia `src/main/resources/application.properties.example` a
> `src/main/resources/application.properties` y pega tu connection string.

1. Entra a https://www.mongodb.com/cloud/atlas y crea una cuenta gratuita.
2. Crea un **Cluster** (M0 es gratis).
3. En **Database Access** crea un usuario con contraseña.
4. En **Network Access** agrega tu IP (o `0.0.0.0/0` para permitir todo, solo para pruebas).
5. Pulsa **Connect → Drivers** y copia el *connection string*, que se ve así:

```
mongodb+srv://USUARIO:CLAVE@cluster0.xxxxx.mongodb.net/?retryWrites=true&w=majority
```

6. Pégalo en `src/main/resources/application.properties`, reemplazando `<CONEXION>` y agregando
   el nombre de la base de datos `autocare`:

```properties
spring.mongodb.uri=mongodb+srv://USUARIO:CLAVE@cluster0.xxxxx.mongodb.net/autocare?retryWrites=true&w=majority
```

---

## 3. Ejecutar

```powershell
cd AutoCare-Pro-Backend
.\mvnw.cmd spring-boot:run
```

Si todo está bien, verás `Started AutoCareApplication` en la consola y la API en:

- Swagger UI: http://localhost:8081/swagger-ui.html
- OpenAPI JSON: http://localhost:8081/v3/api-docs

### Compilar el JAR

```powershell
.\mvnw.cmd clean package
```

---

## 4. Cuentas de prueba (se siembran solas la primera vez)

| Correo | Contraseña | Rol |
|---|---|---|
| `admin@duoc.cl` | `Admin123` | ADMINISTRADOR |
| `vendedor@profesor.duoc.cl` | `Venta123` | VENDEDOR |
| `cliente@duoc.cl` | `Auto123` | CLIENTE |

---

## 5. Endpoints (todos bajo `/api/v1`)

| Método | Ruta | Acceso | Descripción |
|---|---|---|---|
| POST | `/api/v1/auth/login` | Público | Inicia sesión y devuelve un JWT |
| POST | `/api/v1/auth/register` | Público | Registra un CLIENTE |
| GET | `/api/v1/productos` | Público | Lista el catálogo |
| GET | `/api/v1/productos/{id}` | Público | Detalle de un producto |
| POST | `/api/v1/productos` | ADMINISTRADOR | Crea un producto |
| PUT | `/api/v1/productos/{id}` | ADMINISTRADOR | Actualiza un producto |
| DELETE | `/api/v1/productos/{id}` | ADMINISTRADOR | Elimina un producto |
| GET | `/api/v1/usuarios` | ADMINISTRADOR | Lista usuarios |
| GET | `/api/v1/usuarios/{id}` | ADMINISTRADOR | Detalle de usuario |
| POST | `/api/v1/usuarios` | ADMINISTRADOR | Crea un usuario |
| PUT | `/api/v1/usuarios/{id}` | ADMINISTRADOR | Actualiza un usuario |
| DELETE | `/api/v1/usuarios/{id}` | ADMINISTRADOR | Elimina un usuario |
| GET | `/api/v1/ordenes` | ADMINISTRADOR / VENDEDOR | Lista órdenes |
| GET | `/api/v1/ordenes/{id}` | ADMINISTRADOR / VENDEDOR | Detalle de orden |
| POST | `/api/v1/ordenes` | Autenticado | Crea una orden (checkout) |
| PUT | `/api/v1/ordenes/{id}/estado` | ADMINISTRADOR / VENDEDOR | Cambia el estado |
| DELETE | `/api/v1/ordenes/{id}` | ADMINISTRADOR | Elimina una orden |

---

## 6. Autenticación con JWT

1. Obtener el token:

```powershell
$r = Invoke-RestMethod -Method Post http://localhost:8081/api/v1/auth/login `
      -ContentType 'application/json' `
      -Body '{"correo":"admin@duoc.cl","password":"Admin123"}'
$r.token
```

2. Usar el token en las peticiones protegidas:

```powershell
Invoke-RestMethod http://localhost:8081/api/v1/usuarios `
      -Headers @{ Authorization = "Bearer $($r.token)" }
```

Sin token (o con token inválido) la API responde `401`. Con token válido pero rol incorrecto
responde `403`.

---

## 7. Estructura del proyecto

```
src/main/java/cl/duoc/autocare/
├── AutoCareApplication.java   # arranque de Spring Boot
├── config/
│   ├── SecurityConfig.java    # reglas de seguridad por rol + CORS
│   └── DataSeeder.java        # siembra usuarios y productos iniciales
├── security/
│   ├── JwtUtil.java           # genera y valida tokens JWT
│   └── JwtAuthFilter.java     # lee el token de cada peticion
├── model/                     # Producto, Usuario, Orden, ItemOrden, Rol
├── repository/                # interfaces de Spring Data MongoDB
├── service/                   # logica de negocio
├── controller/                # endpoints REST (Swagger)
└── dto/                       # objetos de entrada/salida
```

---

## 8. Integración con el frontend

El frontend React (Evaluación Parcial 2) debe llamar a esta API. Los puntos de conexión son:

- Catálogo: `GET /api/v1/productos` → reemplaza al `ProductsContext` actual.
- Login: `POST /api/v1/auth/login` → reemplaza la autenticación local de `AuthContext`.
- Checkout: `POST /api/v1/ordenes` → reemplaza el guardado local de órdenes en `localStorage`.

El CORS ya está habilitado para `http://localhost:5173` (el puerto de Vite).
