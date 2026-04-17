# Backend - Proyecto Prueba

Este backend está desarrollado con **Spring Boot**, utilizando **Spring Data JPA** para la persistencia y **Swagger UI** para la documentación de la API. Se conecta a una base de datos **SQL Server** desplegada en una instancia EC2 de AWS mediante Docker Compose.

##  Arquitectura

- **Frontend (Angular + Nginx)**: despliegue en EC2, consume los endpoints del backend.
- **Backend (Spring Boot)**: expuesto en el puerto 8080, contiene la lógica de negocio y la API REST.
- **Base de Datos (SQL Server)**: ejecutada en contenedor Docker en EC2, expuesta en el puerto 1433.

##  Funcionamiento

1. El **backend** arranca en el puerto `8080` y expone endpoints REST bajo la ruta `/api`.
2. El **controlador** principal (`PersonaController`) permite consultar y gestionar registros de la tabla `personas`.
3. El **repositorio JPA** (`PersonaRepository`) se encarga de la comunicación con la base de datos.
4. La **base de datos SQL Server** almacena la información, accesible desde el backend mediante JDBC.
5. **Swagger UI** está disponible en:
http://3.90.105.140:8080/swagger-ui.html

Aquí se puede probar la API de manera interactiva.

##  Endpoints principales

- `GET /api/personas` → Devuelve la lista de personas almacenadas en la base de datos.
- (Se pueden añadir más endpoints según la lógica de negocio).

##  Conexión a la base de datos

La configuración se realiza en `application.yaml`:

```yaml
spring:
datasource:
 url: jdbc:sqlserver://52.23.161.12:1433;databaseName=pruebaDB
 username: sa
 password: BaseDeDatos123!
jpa:
 hibernate:
   ddl-auto: update
 show-sql: true
 database-platform: org.hibernate.dialect.SQLServerDialect
