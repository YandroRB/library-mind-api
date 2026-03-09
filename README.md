# 📚 Library-Mind API

Una API REST robusta desarrollada con **Java y Spring Boot** para la gestión automatizada de préstamos de libros. Este proyecto se enfoca en la integridad de los datos, lógica de negocio del lado del servidor y manejo profesional de excepciones.

## 🚀 Características Principales

* **Gestión de Stock en Tiempo Real:** Lógica implementada para validar la disponibilidad de ejemplares antes de procesar un préstamo.
* **Ciclo de Vida del Préstamo:** Flujo completo desde el registro del préstamo (decremento de stock) hasta la devolución (incremento de stock y actualización de fechas).
* **Manejo Global de Excepciones:** Respuestas HTTP claras (404, 400) mediante excepciones personalizadas, evitando errores genéricos del servidor.
* **Arquitectura en Capas:** Separación estricta de responsabilidades (Controller, Service, Repository, Entity, DTO).
* **Documentación Interactiva:** Implementación de Swagger/OpenAPI para pruebas de endpoints sin necesidad de un Frontend.

## 🛠️ Stack Tecnológico

* **Lenguaje:** Java 21+
* **Framework:** Spring Boot 4.x
* **Persistencia:** Spring Data JPA / Hibernate
* **Base de Datos:** PostgreSQL
* **Documentación:** SpringDoc OpenAPI (Swagger)
* **Herramientas:** Maven, Lombok

## 📋 Endpoints Principales (Resumen)

| Método | Endpoint                           | Descripción                                |
|:-------|:-----------------------------------|:-------------------------------------------|
| `POST` | `/api/books`                       | Registra un nuevo libro con stock inicial. |
| `GET`  | `/api/books`                       | Lista todos los libros disponibles.        |
| `POST` | `/api/loans//{bookId}/{profileId}` | Crea un préstamo (Valida stock y usuario). |
| `PUT`  | `/api/loans//{loanId}/return`      | Procesa la devolución y restaura el stock. |
| `GET`  | `/api/loans/user/{profileId}`      | Filtra préstamos activos por usuario.      |
| `POST` | `/api/loans/users`                 | Registra un nuevo usuario.                 |
## ⚙️ Instalación y Ejecución
1. Crea una base de datos con el nombre:
   **book_database** y configura los datos de autentificación de la base de datos en **application.properties**

2. Clonar el repositorio:
   ```bash
   git clone [https://github.com/TU_USUARIO/library-mind-api.git](https://github.com/TU_USUARIO/library-mind-api.git)
   ```
3. Entrar a la carpeta del proyecto:
   ```Bash
   cd library-mind-api
   ```

4. Ejecutar con Maven:
   ```Bash
   ./mvnw spring-boot:run
   ```
5. Acceder a la documentación (Swagger):
http://localhost:8080/swagger-ui.html