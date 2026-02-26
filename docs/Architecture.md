# Architecture – Capas de la API REST

## 🎯 Objetivo

Definir una arquitectura clara, simple y profesional para una API REST en Spring Boot, incluso cuando el proyecto todavía no tenga base de datos.

La meta es separar responsabilidades correctamente desde el inicio, evitando acoplamientos innecesarios y facilitando la escalabilidad futura (base de datos, seguridad, microservicios, etc.).

---

# 🧱 Estructura General

```
com.fede.identity
 ├── controller
 ├── service
 ├── domain
 ├── dto
 ├── exception
 └── config
```

Cada capa tiene una responsabilidad específica. Ninguna capa debe invadir responsabilidades de otra.

---

# 1️⃣ Controller Layer

📂 `controller`

## Responsabilidad

Es la capa HTTP.
Se encarga exclusivamente de:

* Recibir requests (GET, POST, PUT, DELETE)
* Mapear rutas
* Convertir JSON a objetos
* Delegar la lógica al Service
* Devolver respuestas HTTP con códigos correctos

## Qué NO debe hacer

* No contiene lógica de negocio
* No accede directamente a base de datos
* No contiene reglas complejas

## Concepto clave

El Controller es un traductor entre el mundo HTTP y la lógica interna del sistema.

Flujo:

```
HTTP Request → Controller → Service
Service → Controller → HTTP Response
```

---

# 2️⃣ Service Layer

📂 `service`

## Responsabilidad

Contiene la lógica de negocio.

Se encarga de:

* Aplicar reglas
* Validar estados
* Coordinar operaciones
* Orquestar acciones

## Qué NO debe hacer

* No conoce HTTP
* No devuelve ResponseEntity
* No maneja detalles de transporte

## Concepto clave

El Service representa el corazón del sistema.

Debe poder funcionar aunque mañana cambie HTTP por otro protocolo.

---

# 3️⃣ Domain Layer

📂 `domain`

## Responsabilidad

Representa el dominio del sistema.

Son las entidades internas que describen el negocio.

Ejemplo conceptual:

* User
* Role
* Permission

## Concepto clave

El Domain representa cómo el sistema entiende sus datos internamente.

No necesariamente coincide con cómo se exponen por API.

---

# 4️⃣ DTO Layer

📂 `dto`

## Responsabilidad

Define los objetos que viajan por HTTP.

DTO significa Data Transfer Object.

Se usan para:

* Requests (CreateUserRequest)
* Responses (UserResponse)

## ¿Por qué no usar el Domain directamente?

Porque:

* Evita exponer estructura interna
* Permite controlar qué campos se devuelven
* Reduce acoplamiento
* Facilita versionado futuro

## Concepto clave

Domain = dominio interno
DTO = contrato externo

---

# 5️⃣ Exception Layer

📂 `exception`

## Responsabilidad

Centralizar el manejo de errores.

Permite:

* Definir excepciones propias
* Traducir errores internos a respuestas HTTP claras
* Mantener control del formato de error

## Beneficio

Evita repetir try/catch en cada Controller.

Mejora:

* Legibilidad
* Mantenibilidad
* Consistencia

---

# 6️⃣ Config Layer

📂 `config`

## Responsabilidad

Configuraciones del sistema.

Ejemplos:

* Configuración CORS
* Beans personalizados
* Configuración futura de seguridad
* Serialización personalizada

## Concepto clave

Separar configuración de lógica.

---

# 🔁 Flujo Completo de una Request

```
Cliente
   ↓
Controller
   ↓
Service
   ↓
Domain
   ↓
Service
   ↓
Controller
   ↓
Response DTO
   ↓
Cliente
```

---

# 📐 Principios Aplicados

## 1. Separación de responsabilidades

Cada capa hace una sola cosa.

## 2. Bajo acoplamiento

Las capas dependen solo de lo necesario.

## 3. Escalabilidad

Se puede agregar:

* Base de datos
* Seguridad
* Microservicios
* Mensajería

Sin romper la arquitectura.

## 4. Testabilidad

El Service puede testearse sin levantar servidor web.

---

# 🚀 Conclusión

Aunque el proyecto empiece sin base de datos ni seguridad, la arquitectura ya está preparada para crecer.

Primero se entiende el flujo HTTP y la separación de capas.
Después se agregan tecnologías.

La arquitectura no depende de la base de datos.
La base de datos depende de la arquitectura.
