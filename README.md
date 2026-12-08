
# Actividad 9 - API REST de gestión de restaurantes y reservas

## Descripción del proyecto

En esta actividad se amplía el proyecto desarrollado anteriormente mediante Spring Boot, incorporando la gestión de usuarios y reservas.

La aplicación permite gestionar restaurantes, registrar usuarios, realizar reservas y controlar la ocupación de los restaurantes, evitando superar su capacidad máxima.

## Tecnologías utilizadas

- Java 21
- Spring Boot
- Spring Data JPA
- Maven
- H2 Database
- Flyway
- Postman
- IntelliJ IDEA

## Funcionalidades

- Creación, consulta, modificación y eliminación de restaurantes.
- Creación, consulta y eliminación de usuarios.
- Creación y desactivación de reservas.
- Control de la capacidad de los restaurantes.
- Actualización automática de los comensales actuales.
- Validación de datos y gestión de errores.

## Operaciones de la API REST

### Restaurantes

| Método | Ruta | Descripción |
|--------|------|-------------|
| POST | /restaurantes | Crear un restaurante |
| GET | /restaurantes | Listar todos los restaurantes |
| GET | /restaurantes/{id} | Consultar un restaurante por ID |
| PUT | /restaurantes/{id} | Modificar un restaurante |
| DELETE | /restaurantes/{id} | Eliminar un restaurante |

### Usuarios

| Método | Ruta | Descripción |
|--------|------|-------------|
| POST | /usuarios | Crear un usuario |
| GET | /usuarios | Listar todos los usuarios |
| GET | /usuarios/{id} | Consultar un usuario por ID |
| DELETE | /usuarios/{id} | Eliminar un usuario |

### Reservas

| Método | Ruta | Descripción |
|--------|------|-------------|
| POST | /reservas | Realizar una reserva |
| PUT | /reservas/dejar/{usuarioId} | Desactivar todas las reservas activas de un usuario |

Para realizar una reserva se utilizan los siguientes parámetros:

- usuarioId
- restauranteId
- numComensales

## Ejecución del proyecto

1. Descargar o clonar el repositorio.
2. Abrir el proyecto mediante IntelliJ IDEA.
3. Cargar las dependencias de Maven.
4. Ejecutar la clase RestaurantesApplication.
5. Realizar las peticiones HTTP mediante Postman.

URL del servidor: http://localhost:8080

## Base de datos

Se utiliza una base de datos H2 en memoria, cuya estructura se genera automáticamente mediante las migraciones de Flyway.

Para acceder a la consola H2:

- URL: http://localhost:8080/h2-console
- JDBC URL: jdbc:h2:mem:restaurantes
- Usuario: sa
- Contraseña: dejar en blanco.

Los datos almacenados se reinician cada vez que se reinicia la aplicación.

## Pruebas de funcionamiento

Las comprobaciones de la API se han realizado mediante Postman y la consola H2, verificando tanto las respuestas HTTP como las modificaciones realizadas en la base de datos.


