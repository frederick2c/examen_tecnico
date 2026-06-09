# Examen técnico

## 1. Arquitectura general

```
[React :3000]  →  POST /auth/login          →  [api-receptor :8080]  →  valida BCrypt en H2 (usuarios)
[React :3000]  →  POST /api/transacciones   →  [api-receptor :8080]  →  descifra AES-256  →  [api-almacen :8081]  →  guarda en H2 (transacciones)
[Postman]      →  PATCH /api/transacciones  →  [api-almacen :8080]   →  actualiza estatus via @Query
[Postman]      →  GET /api/transacciones    →  [api-almacen :8080]   →  paginación JPA
```

- **api.backend** (puerto 8080): valida JSON, descifra AES-256, redirige a api-almacen con OpenFeign; también valida login, persiste en H2, genera referencia aleatoria, expone consulta paginada y cancelación.
- **frontend** (puerto 3000): cifra el campo `secreto` con AES-256 antes de enviarlo.

---

## 2. Prerequisitos

| Herramienta | Versión mínima | Verificación      |
|-------------|----------------|-------------------|
| JDK         | 17             | `java -version`   |
| Maven       | 3.9+           | `mvn -version`    |
| Node.js     | 18+            | `node -v`         |
| npm         | 9+             | `npm -v`          |

---

## 3. Cómo levantar el proyecto

> Orden importante: primero api-almacen, luego api-receptor, luego el frontend.

**Paso 1 — Levantar api-almacen**

```bash
cd examen-tecnico/api.backend
mvn spring-boot:run
```

Esperar hasta ver: `Started ApiAlmacenApplication`. Verificar consola H2 en `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:almacen_db`, usuario: `sa`, contraseña: vacía).


Esperar hasta ver: `Started ApiReceptorApplication`. El `DataInitializer` inserta automáticamente el usuario `admin`/`Admin123`. Verificar en `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:receptor_db`).

**Paso 3 — Levantar el frontend**

```bash
cd examen-tecnico/frontend
npm install
npm run dev
```

Abrir `http://localhost:3000` en el navegador.

**Credenciales de prueba:** usuario `admin`, contraseña `Admin123`.

---

## 4. Pruebas con Postman

### 4.1 Login

```
POST http://localhost:8080/auth/login
Content-Type: application/json

{
    "usuario": "admin",
    "password": "Admin123"
}
```

Respuesta esperada `200 OK`:
```json
{ "mensaje": "Login exitoso" }
```

Respuesta con credenciales incorrectas `401`:
```json
{ "error": "Credenciales incorrectas" }
```

---

```
POST http://localhost:8080/api/transacciones
Content-Type: application/json

{
    "operacion": "venta",
    "importe": "100.00",
    "cliente": "Angel",
    "secreto": "<RESULTADO_DEL_SCRIPT>"
}
```

Respuesta esperada `200 OK`:
```json
{
    "id": "1",
    "estatus": "Aprobada",
    "referencia": "524371",
    "operacion": "venta"
}
```

```
POST http://localhost:8080/api/transacciones
Content-Type: application/json

{
    "operacion": "venta123",
    "importe": "cien pesos",
    "cliente": "Angel",
    "secreto": "algo"
}
```

Respuesta esperada `400 Bad Request`:
```json
{
    "operacion": "El campo operacion solo acepta caracteres alfabéticos",
    "importe": "El campo importe debe tener formato de moneda, por ejemplo: 100.00"
}
```

---

Usar el `id` y `referencia` que devolvió el POST anterior:

```
PATCH http://localhost:8081/api/transacciones
Content-Type: application/json

{
    "id": 1,
    "referencia": "524371",
    "estatus": "cancelar"
}
```

Respuesta esperada `200 OK`:
```json
{ "mensaje": "Transacción cancelada" }
```

Verificar en la consola H2 de api-almacen que el campo `estatus` cambió a `Cancelada`.

---

```
GET http://localhost:8081/api/transacciones?page=0&size=5&sortBy=id&direction=asc
```

Parámetros disponibles:
- `page`: número de página (inicia en 0)
- `size`: registros por página
- `sortBy`: campo por el que ordenar (`id`, `operacion`, `importe`, `cliente`, `estatus`)
- `direction`: `asc` o `desc`

Respuesta esperada `200 OK` (objeto `Page` de Spring):
```json
{
    "content": [
        {
            "id": 1,
            "operacion": "venta",
            "importe": "100.00",
            "cliente": "Angel",
            "referencia": "524371",
            "estatus": "Cancelada",
            "secreto": "jejdjw134&3#$$"
        }
    ],
    "totalElements": 1,
    "totalPages": 1,
    "size": 5,
    "number": 0
}
```

---