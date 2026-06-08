# Sistema de microservicios - Arquitectura de la imagen

Microservicios:
1. ms-admin-config-server - Spring Cloud Config Server
2. ms-admin-registry-server - Eureka Server
3. ms-admin-api-gateway - Spring Cloud Gateway
4. ms-gestion-instructor - CRUD instructores + OpenFeign
5. ms-gestion-alumno - CRUD alumnos + OpenFeign
6. ms-gestion-taller - CRUD talleres compuesto + OpenFeign

## Orden para ejecutar en IntelliJ IDEA

1. Abrir la carpeta `microservicios-admin` en IntelliJ IDEA.
2. Esperar que Maven descargue dependencias.
3. Levantar en este orden:
   - `MsAdminConfigServerApplication`
   - `MsAdminRegistryServerApplication`
   - `MsAdminApiGatewayApplication`
   - `MsGestionInstructorApplication`
   - `MsGestionAlumnoApplication`
   - `MsGestionTallerApplication`
4. Verificar Eureka: http://localhost:8761
5. Verificar Gateway: http://localhost:8080

## Puertos

- Config Server: 8888
- Eureka Registry: 8761
- API Gateway: 8080
- Instructor: 8081
- Alumno: 8082
- Taller: 8083

## Rutas por Gateway

- http://localhost:8080/api/instructores
- http://localhost:8080/api/alumnos
- http://localhost:8080/api/talleres

## Swagger / OpenAPI

- Instructor: http://localhost:8081/swagger-ui.html
- Alumno: http://localhost:8082/swagger-ui.html
- Taller: http://localhost:8083/swagger-ui.html

## Docker Compose

```bash
mvn clean package -DskipTests
docker compose up --build
```

## Base de datos

Por defecto cada microservicio de negocio usa H2 en memoria para que puedas probar rápido en IntelliJ.
Luego puedes cambiar a PostgreSQL/MySQL en `config-repo/*.yml`.
