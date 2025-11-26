---
trigger: always_on
description: 
globs: 
---

# 🏗️ Estructura del Proyecto Spring Core

Este documento describe la organización, convenciones y reglas de la estructura del proyecto Spring Core, siguiendo los principios de Clean Architecture y buenas prácticas de desarrollo con Spring Boot.

## 📁 Estructura de Directorios

```
src/
├── main/
│   ├── java/
│   │   └── com/
│   │       └── template/
│   │           └── spring/
│   │               └── core/
│   │                   ├── application/           # Capa de Aplicación
│   │                   │   ├── mapper/           # Mappers (MapStruct)
│   │                   │   ├── port/             # Puertos (interfaces)
│   │                   │   └── service/          # Servicios de aplicación
│   │                   │
│   │                   ├── domain/                # Capa de Dominio
│   │                   │   ├── model/            # Entidades de dominio
│   │                   │   └── repository/       # Interfaces de repositorio
│   │                   │
│   │                   ├── infrastructure/        # Capa de Infraestructura
│   │                   │   ├── config/           # Configuraciones
│   │                   │   ├── persistence/      # Persistencia (JPA, etc.)
│   │                   │   │   └── repository/   # Implementaciones de repositorios
│   │                   │   └── rest/             # Clientes HTTP, API clients
│   │                   │
│   │                   └── web/                  # Capa de Presentación
│   │                       ├── controller/       # Controladores REST
│   │                       └── dto/              # DTOs de entrada/salida
│   │
│   └── resources/
│       ├── application.yml       # Configuración principal
│       └── db/                   # Scripts de base de datos
│
└── test/                         # Pruebas unitarias y de integración
```

## 🏛️ Arquitectura por Capas


REGLAS IMPORTANTES:
los controladores que se creen nuevos tienen que tener la informacion de swagger tal cual esta como ejemplo en crudController

## 📦 Paquete Common (Utilidades Compartidas)

### Ubicación: `/src/main/java/com/template/spring/common/`

### 1. Módulo CRUD Genérico


- **Ubicación**: `common/crud/`
- **Propósito**: Proporciona implementaciones genéricas para operaciones CRUD estándar
- **Componentes Clave**:
  - `CrudController<T, I, D, B, R>`: Controlador base con endpoints REST estándar
  - `CrudService<I, D>`: Interfaz para servicios CRUD
  - `CrudServiceImpl<T, I, D, B, R>`: Implementación base del servicio
  - `CrudRepository<T, I>`: Interfaz para repositorios
  - `CrudRepositoryImpl<T, I, D, B, R>`: Implementación base del repositorio
  - `CrudMapper<T, D, B, R>`: Interfaz para mapeo entre entidades, DTOs y BOs

### 2. Módulo de Logging
- **Ubicación**: `common/aspect/`
- **Propósito**: Manejo centralizado de logs en la aplicación
- **Componentes Clave**:
  - `LoggingAspect`: Aspecto que intercepta y registra la ejecución de métodos
    - Registra entrada/salida de métodos
    - Manejo centralizado de excepciones
    - Filtrado automático de mappers

### 3. Beneficios de la Implementación
- **Reducción de Código**: Elimina la necesidad de implementar código repetitivo
- **Consistencia**: Asegura un comportamiento uniforme en toda la aplicación
- **Mantenibilidad**: Las mejoras o correcciones se aplican en un solo lugar
- **Escalabilidad**: Fácil de extender para casos de uso específicos

### 4. Uso Típico
1. **Controladores**: Extender `CrudController`
   ```java
   [RestController](cci:4://file://RestController:0:0-0:0)
   [RequestMapping("/employees")](cci:4://file://RequestMapping("/employees"):0:0-0:0)
   public class EmployeeController extends CrudController<Employee, String, EmployeeDTO, EmployeeDBO, EmployeeDTOResponse> {
       // Implementación específica si es necesaria
   }


### 1. Capa de Dominio (Domain Layer)

- **Responsabilidad**: Contiene la lógica de negocio central del sistema.
- **Ubicación**: `/src/main/java/com/template/spring/core/domain/`
- **Características**:
  - Incluye las entidades de dominio (ej: `Employee`)
  - Define interfaces de repositorio (puertos de salida)
  - No debe tener dependencias de frameworks externos
  - Las entidades son inmutables (usando `@Value` de Lombok)

### 2. Capa de Aplicación (Application Layer)

- **Responsabilidad**: Orquesta el flujo de datos entre las capas y maneja los casos de uso.
- **Ubicación**: `/src/main/java/com/template/spring/core/application/`
- **Componentes**:
  - **Servicios de Aplicación**: Implementan la lógica de casos de uso
  - **Mappers**: Transforman entre entidades y DTOs (usando MapStruct)
  - **Puertos**: Interfaces que definen contratos para la comunicación con el exterior

### 3. Capa de Infraestructura (Infrastructure Layer)

- **Responsabilidad**: Implementa las interfaces definidas en las capas superiores.
- **Ubicación**: `/src/main/java/com/template/spring/core/infrastructure/`
- **Componentes**:
  - **Persistencia**: Implementaciones de repositorios JPA
  - **Configuración**: Configuraciones de Spring y beans
  - **Clientes Externos**: Implementaciones de clientes para servicios externos

### 4. Capa Web/API (Web Layer)

- **Responsabilidad**: Maneja las peticiones HTTP y serialización/deserialización.
- **Ubicación**: `/src/main/java/com/template/spring/core/web/`
- **Características**:
  - Controladores REST con validación de entrada
  - DTOs para transferencia de datos
  - Manejo centralizado de excepciones

## 🔄 Flujo de Datos Típico

1. **Petición HTTP** → `Controller` → Valida entrada (DTOs)
2. `Controller` → Llama a `Service` (caso de uso)
3. `Service` → Usa `Repository` (interfaz del dominio)
4. `Repository` → Implementación concreta (JPA, etc.)
5. **Respuesta** ← `Service` procesa resultados → `Controller` → **Respuesta HTTP**

## 📝 Convenciones de Código

### Nomenclatura

- **Entidades**: Sustantivos en singular (`Employee`, `Product`)
- **Repositorios**: `[Entidad]Repository` (interfaz) y `[Entidad]JpaRepository` (implementación)
- **Servicios**: `[Entidad]Service` para lógica de negocio
- **DTOs**: `[Entidad]DTO` (entrada) y `[Entidad]DTOResponse` (salida)
- **Mappers**: `[Entidad]Mapper` (interfaz) y `[Entidad]MapperImpl` (implementación generada)

### Inmutabilidad

- Usar `@Value` de Lombok para entidades inmutables
- Preferir constructores sobre setters
- Usar `@Builder` para construcción fluida de objetos complejos

### Documentación

- Documentar APIs con JavaDoc
- Usar anotaciones de validación (`@NotNull`, `@Size`, etc.)
- Incluir mensajes de validación descriptivos

## 🛠️ Configuración Técnica

- **Java 17**: Versión LTS con soporte a largo plazo
- **Spring Boot 3.3.10**: Última versión estable
- **Lombok**: Para reducir código boilerplate
- **MapStruct**: Para mapeo entre objetos
- **JPA/Hibernate**: Para persistencia de datos
- **Validación**: Usar anotaciones de validación de Bean Validation

## ✅ Pruebas

- **Unitarias**: Probar servicios y componentes aislados
- **Integración**: Probar flujos completos con `@SpringBootTest`
- **Repositorios**: Usar `@DataJpaTest`
- **Controladores**: Usar `@WebMvcTest`

## 🔄 CI/CD

- **GitHub Actions**: Para integración continua
- **SonarQube**: Análisis estático de código
- **Dependabot**: Actualización automática de dependencias

## 📦 Dependencias Principales

- Spring Boot Starters (Web, Data JPA, Validation)
- Lombok
- MapStruct
- H2 (para desarrollo y pruebas)
- SpringDoc OpenAPI (documentación de API)

## 🚀 Despliegue

- Perfiles de Spring para diferentes entornos (dev, test, prod)
- Configuración externa con `application-{profile}.yml`
- Empaquetado como JAR ejecutable

## 🔄 Convenciones de Git

- **Ramas**:
  - `main`: Rama principal de producción
  - `develop`: Rama de desarrollo
  - `feature/*`: Para nuevas características
  - `bugfix/*`: Para corrección de errores
  - `release/*`: Para preparación de releases

- **Commits**: Usar mensajes descriptivos en inglés
- **Pull Requests**: Requieren revisión de al menos un desarrollador

## 📚 Recursos Adicionales

- [Guías oficiales de Spring Boot](https://spring.io/guides)
- [Clean Architecture - Robert C. Martin](https://blog.cleancoder.com/uncle-bob/2012/08/13/the-clean-architecture.html)
- [Baeldung Spring Guides](https://www.baeldung.com/spring-boot)

---

*Última actualización: Noviembre 2023*
*Equipo de Desarrollo - Spring Core Template*