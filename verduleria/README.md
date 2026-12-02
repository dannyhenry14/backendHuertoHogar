# HuertoHogar – Backend

API REST de la tienda online HuertoHogar, hecha con Spring Boot. Se conecta a MySQL, usa Spring Security con JWT y documenta los endpoints en Swagger.

## Repositorios

- Backend: https://github.com/dannyhenry14/backendHuertoHogar
- Frontend: https://github.com/dannyhenry14/huertohogar-react

## Tecnologías

- Java 21 y Spring Boot 4.2.0
- Spring Data JPA y MySQL (base `verduleria`)
- Spring Security con JWT (el token dura 15 minutos y lleva el rol)
- BCrypt para guardar contraseñas
- springdoc (Swagger)

## Cómo ejecutarlo en tu computador

Requisitos: Java 21 y MySQL con una base de datos llamada `verduleria` y el usuario `usuario_verduleria`.

La contraseña de MySQL no está en el código: se lee de la variable de entorno `DB_PASSWORD`. En PowerShell:

```powershell
$env:DB_PASSWORD="<contraseña-de-mysql>"
.\mvnw.cmd spring-boot:run
```

Opcionalmente puedes definir `JWT_SECRET`. Si no existe, se usa una clave de desarrollo (solo para pruebas locales).

Hibernate crea o ajusta las tablas solas (`ddl-auto=update`). Al arrancar, `CargadorDatos` crea datos iniciales, incluido un usuario administrador de prueba.

## Compilar

```powershell
.\mvnw.cmd clean package -DskipTests
```

Genera `target/verduleria-0.0.1-SNAPSHOT.jar`.

## Swagger

Con el backend corriendo: http://localhost:8080/swagger-ui.html

En el servidor de producción el backend escucha solo en `127.0.0.1:8080` y el puerto no está abierto a internet. Swagger se ve mediante un túnel SSH. Para probar endpoints protegidos: hacer login en `POST /api/auth/login`, copiar el valor de `token` (sin comillas) y pegarlo en el botón **Authorize**.

## Autenticación y roles

1. `POST /api/auth/registro` crea un usuario con rol cliente (responde 409 si el correo o el RUN ya existen).
2. `POST /api/auth/login` devuelve un JWT con el rol en el campo `rol`.
3. El `JwtFilter` lee el token en cada petición y `SecurityConfig` decide el acceso.
4. Sin token o con token inválido responde **401**. Con token válido pero sin el rol necesario responde **403**.

## Permisos por endpoint

| Endpoint | Acceso |
|---|---|
| `POST /api/auth/login`, `POST /api/auth/registro` | Público |
| `GET /api/categoria/**`, `GET /api/producto/**` | Público |
| `POST`, `PUT`, `DELETE` de `/api/categoria/**` y `/api/producto/**` | Solo ADMIN |
| `GET /api/usuario/perfil` | Usuario con sesión |
| Resto de `/api/usuario/**` | Solo ADMIN |
| `POST /api/pedido`, `GET /api/pedido/mis-pedidos` | Usuario con sesión |
| Resto de `/api/pedido/**` | Solo ADMIN |
| `/api/detallePedido/**` | Solo ADMIN |
| Cualquier otra ruta | Usuario con sesión |

## Limitaciones conocidas

- La contraseña del administrador de prueba está escrita en `CargadorDatos` (código público).
- CORS está abierto a cualquier origen.
- Los controladores no validan los datos de entrada; la validación está en los formularios del frontend.
- Un token vencido no se puede renovar.
- El sitio usa `http`, sin certificado.