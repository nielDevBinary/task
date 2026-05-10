# 📌 Task Management API

API REST desarrollada con Spring Boot para la gestión de tareas (Tasks).  
Permite crear, listar, actualizar y eliminar tareas utilizando una arquitectura limpia basada en capas.

---

# 🚀 Tecnologías Utilizadas

- Java 21
- Spring Boot
- Spring Web
- Spring Data JPA
- Jakarta Validation
- Swagger / OpenAPI
- Maven
- UUID
- REST API

---

# 🏗️ Arquitectura

| Capa | Responsabilidad |
|---|---|
| Controller | Manejo de endpoints HTTP |
| Service | Lógica de negocio |
| Repository | Acceso a datos |
| DTO | Transferencia de datos |
| Mapper | Conversión Entity ↔ DTO |
| Exception | Manejo de errores |

---

# 📌 Entidad Task

Cada tarea contiene:

| Campo | Tipo |
|---|---|
| id | UUID |
| title | String |
| description | String |
| dueDate | Instant / LocalDate |
| status | TaskStatus |
| priority | TaskPriority |
| created | Instant |
| updated | Instant |

---

# 📖 Estados de la Tarea

```java
OPEN
COMPLETE
```

---

# ⚡ Endpoints

## 🔹 Crear tarea

### POST `/api/v1/tasks`

### Request

```json
{
  "title": "Aprender Spring Boot",
  "description": "Estudiar arquitectura REST",
  "dueDate": "2026-05-20T00:00:00Z",
  "priority": "HIGH"
}
```

### Response — 201 CREATED

```json
{
  "id": "3f9f7b5c-59e5-4c3d-a2a5-2f77d6f3b222",
  "title": "Aprender Spring Boot",
  "description": "Estudiar arquitectura REST",
  "status": "OPEN",
  "priority": "HIGH"
}
```

---

## 🔹 Listar tareas

### GET `/api/v1/tasks`

### Response — 200 OK

```json
[
  {
    "id": "3f9f7b5c-59e5-4c3d-a2a5-2f77d6f3b222",
    "title": "Aprender Spring Boot",
    "status": "OPEN",
    "priority": "HIGH"
  }
]
```

---

## 🔹 Obtener tarea por ID

### GET `/api/v1/tasks/{taskId}`

### Response — 200 OK

```json
{
  "id": "3f9f7b5c-59e5-4c3d-a2a5-2f77d6f3b222",
  "title": "Aprender Spring Boot",
  "description": "Estudiar arquitectura REST",
  "status": "OPEN",
  "priority": "HIGH"
}
```

---

## 🔹 Actualizar tarea

### PUT `/api/v1/tasks/{taskId}`

### Request

```json
{
  "title": "Aprender Spring Boot Avanzado",
  "description": "Practicar Swagger y JWT",
  "dueDate": "2026-05-25T00:00:00Z",
  "status": "IN_PROGRESS",
  "priority": "MEDIUM"
}
```

### Response — 200 OK

```json
{
  "id": "3f9f7b5c-59e5-4c3d-a2a5-2f77d6f3b222",
  "title": "Aprender Spring Boot Avanzado",
  "status": "IN_PROGRESS",
  "priority": "MEDIUM"
}
```

---

## 🔹 Eliminar tarea

### DELETE `/api/v1/tasks/{taskId}`

### Response — 204 NO CONTENT

---

# ❌ Manejo de Errores

La API implementa manejo de excepciones personalizado.

## Task no encontrada

```json
{
  "timestamp": "2026-05-10T20:00:00Z",
  "status": 404,
  "error": "Task not found"
}
```

---

# 🧩 Uso de DTOs

El proyecto utiliza DTOs para:

- evitar exponer entidades directamente
- validar datos de entrada
- separar dominio y presentación
- mantener una arquitectura limpia

---

# 🔄 Uso de Mapper

`TaskMapper` se encarga de transformar:

```txt
DTO → Domain → Entity
Entity → DTO
```

Esto mejora:

- mantenibilidad
- desacoplamiento
- escalabilidad

---

# 📘 Swagger / OpenAPI

La documentación interactiva está disponible en:

```txt
http://localhost:8080/swagger-ui.html
```

o

```txt
http://localhost:8080/swagger-ui/index.html
```

---

# ▶️ Cómo Ejecutar el Proyecto

## 1. Clonar repositorio

```bash
git clone <repository-url>
```

---

## 2. Entrar al proyecto

```bash
cd task-api
```

---

## 3. Ejecutar aplicación

```bash
./mvnw spring-boot:run
```

---

# 🧪 Validaciones

La API utiliza:

```java
@Valid
```

junto con Jakarta Validation para validar requests automáticamente.

---

# 📌 Buenas Prácticas Aplicadas

- Arquitectura por capas
- Separación de responsabilidades
- DTO Pattern
- Mapper Pattern
- RESTful API Design
- UUID como identificador
- Manejo centralizado de errores
- Validación de datos

