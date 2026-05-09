# Contratos de API — Acordados en Fase 0

Versión 1.0 — Cualquier cambio aquí debe avisarse al otro miembro del equipo.

## Microservicio Vehículos (puerto 8081, base path `/vehiculos`)

### Modelo `Vehiculo`

| Campo       | Tipo    | Notas                                       |
|-------------|---------|---------------------------------------------|
| id          | Long    | autoincremental                             |
| marca       | String  | obligatorio                                 |
| modelo      | String  | obligatorio                                 |
| matricula   | String  | obligatorio, único                          |
| tipo        | enum    | TURISMO, SUV, FURGONETA, MOTO               |
| precioDia   | BigDecimal | obligatorio, ≥ 0                         |
| disponible  | boolean | true por defecto                            |

### Endpoints

| Método | Ruta                              | Descripción                          |
|--------|-----------------------------------|--------------------------------------|
| GET    | `/vehiculos`                      | Listar todos                         |
| GET    | `/vehiculos/{id}`                 | Obtener uno                          |
| GET    | `/vehiculos/disponibles`          | Solo disponibles                     |
| GET    | `/vehiculos/buscar?marca=&tipo=`  | Búsqueda por filtros opcionales      |
| POST   | `/vehiculos`                      | Crear                                |
| PUT    | `/vehiculos/{id}`                 | Actualizar (sustitución total)       |
| DELETE | `/vehiculos/{id}`                 | Eliminar                             |
| PATCH  | `/vehiculos/{id}/estado`          | Cambiar estado (uso interno)         |

### Códigos de estado

- `200 OK` — éxito en GET/PUT/PATCH/DELETE
- `201 Created` — éxito en POST
- `400 Bad Request` — datos inválidos
- `404 Not Found` — vehículo no existe
- `409 Conflict` — matrícula duplicada / estado no cambiable

### Body de PATCH `/vehiculos/{id}/estado`

```json
{ "disponible": false }
```

---

## Microservicio Operaciones (puerto 8082, base path `/operaciones`)

### Modelo `SolicitudAlquiler`

| Campo        | Tipo       | Notas                                 |
|--------------|------------|---------------------------------------|
| id           | Long       | autoincremental                       |
| vehiculoId   | Long       | referencia al ID en `vehiculos`       |
| clienteId    | Long       | identificador externo (mock)          |
| fechaInicio  | LocalDate  | obligatorio                           |
| fechaFin     | LocalDate  | obligatorio, ≥ fechaInicio            |
| estado       | enum       | ACTIVA, CANCELADA, FINALIZADA         |
| precioTotal  | BigDecimal | calculado: días × precioDia           |

### Endpoints

| Método | Ruta                            | Descripción                           |
|--------|---------------------------------|---------------------------------------|
| GET    | `/operaciones`                  | Listar todas                          |
| GET    | `/operaciones/{id}`             | Obtener una                           |
| POST   | `/operaciones`                  | Crear (valida disponibilidad)         |
| PUT    | `/operaciones/{id}/cancelar`    | Cancelar y liberar el vehículo        |

### Body de POST `/operaciones`

```json
{
  "vehiculoId": 1,
  "clienteId": 100,
  "fechaInicio": "2026-05-15",
  "fechaFin": "2026-05-20"
}
```

### Códigos de estado

- `200 OK` — éxito en GET/PUT
- `201 Created` — solicitud creada
- `400 Bad Request` — fechas inválidas
- `404 Not Found` — vehículo o solicitud no existe
- `409 Conflict` — vehículo no disponible

---

## Reglas de comunicación entre servicios

- Operaciones consulta a Vehículos por **nombre lógico Eureka** (`lb://vehiculos`), nunca por IP/puerto fijo.
- Cuando se crea una solicitud, Operaciones llama a `PATCH /vehiculos/{id}/estado` con `{ "disponible": false }`.
- Cuando se cancela, llama con `{ "disponible": true }`.
- Si Vehículos está caído, Operaciones devuelve `503 Service Unavailable`.

## Puertos asignados

| Componente   | Local | Docker (host) |
|--------------|-------|---------------|
| Eureka       | 8761  | 8761          |
| Gateway      | 8080  | 8080          |
| Vehículos    | 8081  | 8081          |
| Operaciones  | 8082  | 8082          |
| MariaDB      | 3306 (XAMPP) | 3307 (host) → 3306 (interno) |
