# 📚 API de Gestión de Tareas - Arquitectura de Capas Estricta

## Descripción
Este proyecto implementa una API RESTful para la gestión de tareas, desarrollada bajo los principios de la **Arquitectura de Capas Estricta**. El objetivo principal es garantizar una separación clara de responsabilidades, donde cada capa tiene una función específica y las dependencias fluyen en una sola dirección.

## Estructura de la Arquitectura
Para cumplir con los requisitos del laboratorio, el proyecto se organizó en las siguientes capas:

1.  **Capa de Presentación (Presentation):** Contiene los controladores REST (`TareaController`) que gestionan las peticiones HTTP y las respuestas.
2.  **Capa de Servicio (Service):** Contiene la lógica de negocio (`TareaService`), actuando como intermediario entre la presentación y los datos.
3.  **Capa de Infraestructura (Infrastructure):** Gestiona el acceso a datos mediante repositorios de Spring Data JPA (`TareaRepository`).
4.  **Capa de Dominio (Domain):** Define las entidades del corazón del negocio (`Tarea`) y sus reglas de validación.



## Tecnologías Utilizadas
* **Java 17+**
* **Spring Boot 3.2.x**
* **Spring Data JPA** (Persistencia)
* **H2 Database** (Base de datos en memoria)
* **Jakarta Validation** (Validación de datos)
* **Maven** (Gestor de dependencias)

---

## Evidencias de Verificación (Checkpoints)

A continuación, se presentan las capturas de pantalla que demuestran el cumplimiento de los puntos de verificación requeridos en la rúbrica, utilizando **Postman** como herramienta de pruebas.

### 1. Lista Inicial Vacía
Verificación de que el sistema inicia correctamente con una base de datos limpia (Estado 200 OK).
![GET Vacio](img/1_GET_VACIO.png)

### 2. Creación de Tarea (Válido)
Registro exitoso de una nueva tarea enviando un JSON correcto (Estado 201 Created).
![POST Valido](img/2_POST_VALIDO.png)

### 3. Validación de Datos (Sin Título)
Prueba de que el sistema rechaza peticiones incompletas gracias a `@Valid` (Estado 400 Bad Request).
![POST Invalido](img/3_POST_INVALIDO.png)

### 4. Búsqueda de ID Inexistente
Manejo de excepciones cuando se solicita un recurso que no existe (Estado 404 Not Found).
![GET 404](img/4_GET_404.png)

### 5. Eliminación de Tarea
Verificación de borrado físico en la base de datos (Estado 204 No Content).
![DELETE](img/6_DELETE.png)

### 6. Logs de Consola (Arquitectura Limpia)
Evidencia de que los logs de Spring Boot y Hibernate reflejan una ejecución organizada sin mezcla de responsabilidades entre capas.
![Logs](img/7_LOGS.png)