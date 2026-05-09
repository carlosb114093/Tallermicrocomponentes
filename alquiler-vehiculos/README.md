# Alquiler de Vehiculos - Microservicios

Proyecto de microservicios con Spring Boot 3.3 y Spring Cloud (Eureka + Gateway).

## Servicios

- **eureka** (8761): registro de servicios.
- **gateway** (8080): punto de entrada, redirige a los demas.
- **vehiculos** (8081): CRUD de vehiculos.
- **operaciones** (8082): solicitudes de alquiler. Llama a vehiculos por Feign.

## Requisitos

- JDK 21
- Maven
- XAMPP con MariaDB (puerto 3306) para desarrollo local.
- Docker Desktop para desplegar todo en contenedores.

## Ejecutar en local (con IntelliJ)

1. Arrancar XAMPP y crear las dos bases de datos en phpMyAdmin:
   ```sql
   CREATE DATABASE vehiculos_db;
   CREATE DATABASE operaciones_db;
   ```
2. Arrancar los servicios en este orden desde IntelliJ:
   eureka -> gateway -> vehiculos -> operaciones.
3. (Opcional) Cargar datos de prueba ejecutando `seed.sql` en phpMyAdmin.

## Ejecutar con Docker

Antes de levantar los contenedores hay que generar los `.jar` de cada servicio:

```
cd eureka && mvn package -DskipTests && cd ..
cd gateway && mvn package -DskipTests && cd ..
cd vehiculos && mvn package -DskipTests && cd ..
cd operaciones && mvn package -DskipTests && cd ..
```

Luego:

```
docker compose up --build
```

## Endpoints principales (via Gateway)

- `GET /api/vehiculos`
- `GET /api/vehiculos/disponibles`
- `GET /api/vehiculos/buscar?marca=Toyota&tipo=SUV`
- `POST /api/vehiculos`
- `POST /api/operaciones`
- `PUT /api/operaciones/{id}/cancelar`

Mas detalle en el contrato `API-CONTRACTS.md`.

## Reparto de trabajo

- Persona A: eureka, gateway, vehiculos.
- Persona B: operaciones, dockerizacion.
