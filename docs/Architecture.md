# Identity API

API REST desarrollada con Spring Boot siguiendo principios de Clean Architecture.

El objetivo del proyecto es aprender y aplicar buenas prácticas reales de arquitectura, separación de capas, inversión de dependencias y diseño orientado a dominio, antes de incorporar persistencia real o seguridad.

---

# Estado actual del proyecto

La aplicación actualmente:

* Expone endpoints REST para gestión de usuarios
* Implementa validaciones con Bean Validation
* Maneja errores de forma centralizada
* Utiliza UUID como identificador
* Implementa persistencia en memoria
* Aplica Clean Architecture básica

No utiliza base de datos ni JPA en esta etapa.

---

# Estructura del proyecto (Clean Architecture)

```
com.fede.identity
│
├── domain
│   └── user
│        └── User.java
│
├── application
│   ├── port
│   │     └── UserRepository.java
│   └── usecase
│         └── UserService.java
│
├── infrastructure
│   └── repository
│         └── InMemoryUserRepository.java
│
├── interfaces
│   └── rest
│         └── UserController.java
│
├── dto
├── mapper
├── exception
└── config
```

---

# Descripción de capas

## Domain

Contiene el modelo de negocio puro.
No depende de Spring ni de frameworks.
Protege su estado mediante encapsulamiento y factory methods.

## Application

Define los casos de uso y los contratos necesarios (ports).
Depende únicamente del dominio.

## Infrastructure

Implementa los contratos definidos por la aplicación.
Contiene detalles técnicos (en este caso, repositorio en memoria).

## Interfaces

Expone la aplicación al mundo exterior.
Actualmente implementado mediante REST Controllers.

---

# Principios aplicados

* Separación de responsabilidades
* Inversión de dependencias
* Dominio desacoplado de infraestructura
* Validaciones en capa de entrada
* Manejo centralizado de excepciones

---

# Próximos pasos (roadmap)

1. Testing unitario y de integración
2. Mejora del dominio con Value Objects
3. Persistencia real con JPA manteniendo el dominio limpio
4. Seguridad con Spring Security

---

# Ejecución

Requisitos:

* Java 21
* Maven

Comando:

```
mvn spring-boot:run
```

La aplicación levanta por defecto en:

```
http://localhost:8080
```

---

Proyecto en evolución con foco en aprendizaje de arquitectura profesional.
