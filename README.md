# Páginas Vivas API

API REST desarrollada con **Spring Boot** para la asignatura de Acceso a Datos, orientada a la gestión de una red social de lectura conectada a una base de datos relacional (MariaDB).

## En qué consta el proyecto

* **Modelo y DTOs:** cinco entidades principales (`Author`, `Book`, `Publisher`, `Review` y `User`) relacionadas entre sí, con DTOs de entrada/salida (`*InDTO` / `*OutDTO`) y campos autocalculados en la capa de Service.
* **CRUD y relaciones:** operaciones `GET`, `GET` por ID, `POST`, `PUT` y `DELETE` sobre cada entidad, además de endpoints para consultar o gestionar relaciones (`GET /authors/{authorId}/books`, `GET /publishers/{publisherId}/books`, `GET /books/{bookId}/reviews`, `GET /users/{userId}/reviews`, `GET /users/{userId}/books`, `POST` y `DELETE` en `/users/{userId}/books/{bookId}`).
* **Filtros y consultas:** filtrado por hasta 3 parámetros en listados `GET ALL` de las 5 entidades con consultas JPQL, al igual que en 3 listados de búsquedas más.
* **Gestión de errores:** control por controlador con `@ExceptionHandler` devolviendo `ErrorDTO` para validaciones (`400`), tipos inválidos en parámetros (`400`), recursos no encontrados (`404`), conflictos de duplicados o integridad (`409`) y errores genéricos (`500`).
* **Especificación OpenAPI:** archivo `paginas-vivas.yaml` con rutas, esquemas de entrada/salida y respuestas de éxito y error.
* **Mock con WireMock:** carpeta `mockapi/` con `mappings/` y `__files/` para simular respuestas `20X`, `400`, `404` y `500`.
* **Pruebas en Postman:** colección parametrizada para ejecutar y validar los endpoints con el Runner.

## Puesta en marcha

### 1. Base de datos y configuración
1. Arranca **MariaDB** y crea la base de datos configurada en el proyecto en el archivo `application.yml` con su usuario para poder acceder a ella.

### 2. Ejecutar la API Spring Boot
1. Abre el proyecto en tu IDE o en terminal con la carpeta raíz de este.
2. Ejecuta la aplicación con el comando mvn spring-boot:run, teniendo Maven en tu PATH de variables de entorno.
3. Comprueba las peticiones contra `http://localhost:8080` y la continuación de los endpoints, recordando que tu BD no estará poblada.

### 3. Ejecutar WireMock (API Mock)
1. Sitúate en la carpeta `mockapi/` desde la terminal y lanza este comando java -jar wiremock-standalone-3.13.2.jar.
