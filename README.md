# 📘 Sistema de Gestión para Coleccionistas de Láminas de Álbumes

[![Java](https://img.shields.io/badge/Java-17%20LTS-ED8B00?logo=openjdk&logoColor=white)](https://openjdk.org/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.3.5-6DB33F?logo=springboot&logoColor=white)](https://spring.io/projects/spring-boot)
[![Spring Data JPA](https://img.shields.io/badge/Spring%20Data-JPA-6DB33F?logo=spring&logoColor=white)](https://spring.io/projects/spring-data-jpa)
[![MySQL](https://img.shields.io/badge/Database-MySQL%208-4479A1?logo=mysql&logoColor=white)](https://www.mysql.com/)
[![JUnit 5](https://img.shields.io/badge/Tests-JUnit%205%20%2B%20MockMvc-25A162?logo=junit5&logoColor=white)](https://junit.org/junit5/)
[![Build](https://img.shields.io/badge/Build-Maven-C71A36?logo=apachemaven&logoColor=white)](https://maven.apache.org/)

Proyecto final correspondiente al **Examen Transversal** del **Instituto Profesional San Sebastián (IPSS)** para la gestión integral de álbumes y colecciones de láminas mediante una **API REST** desarrollada con **Spring Boot**, **Spring Data JPA**, **MySQL**, **Bean Validation** y **Auditoría en tiempo real**.

---

## 📋 1. Descripción General del Proyecto

El sistema permite a los coleccionistas administrar sus álbumes y llevar un control preciso de su inventario de láminas, automatizando el cálculo de **láminas faltantes** y **láminas repetidas** (con su cantidad exacta de copias disponibles para intercambio).

### Módulos principales
1. **Gestión de Álbumes (`/api/albums`):**
   - Creación, consulta, actualización y eliminación (CRUD completo) de álbumes con portada, fecha de lanzamiento, tipos de láminas y total de láminas esperadas.
2. **Gestión de Láminas y Carga de Fotos (`/api/laminas`, `/api/albums/{albumId}/laminas`):**
   - Registro individual y **carga masiva por lote** (`POST /lote`), sumando automáticamente unidades cuando una lámina ya existe en el álbum.
   - Carga opcional de fotografía por lámina (`POST /api/laminas/{id}/foto` vía `multipart/form-data`, máx. 5 MB, formatos `.jpg`, `.jpeg`, `.png`, `.webp`).
3. **Seguimiento Inteligente (Faltantes y Repetidas):**
   - Cálculo dinámico de números faltantes (`1..totalLaminasEsperadas`) y listado de láminas repetidas con `cantidadTotal` y `cantidadRepetidas`.
4. **Validaciones, Bloqueo Optimista y Auditoría en Tiempo Real:**
   - Validación declarativa con Jakarta Bean Validation + reglas de negocio y manejo global de excepciones (`@RestControllerAdvice`).
   - Superclase `@MappedSuperclass` `Auditable` con `@CreatedDate`, `@LastModifiedDate`, `@CreatedBy`, `@LastModifiedBy` y `@Version` (bloqueo optimista).
   - Bitácora persistente `audit_logs` (`/api/auditoria`) que conserva el rastro histórico incluso ante eliminaciones físicas.

---

## 🏛️ 2. Arquitectura y Estructura del Código

El proyecto aplica una **arquitectura en capas** estricta: los controladores gestionan el protocolo HTTP y la validación de entrada mediante DTOs; los servicios encapsulan la lógica de negocio y la demarcación transaccional (`@Transactional`); y los repositorios abstraen la persistencia relacional en MySQL mediante Spring Data JPA.

```text
album-laminas-ipss/
├── pom.xml
├── .env.example
├── .gitignore
├── README.md
├── docs/
│   ├── API_DOCUMENTACION.md
│   ├── PLAN_DE_PRUEBAS.md
│   └── ESTRUCTURA_INFORME_IPSS.md
├── src/
│   ├── main/
│   │   ├── java/cl/ipss/albumlaminas/
│   │   │   ├── AlbumLaminasApplication.java
│   │   │   ├── config/
│   │   │   │   └── AuditingConfig.java
│   │   │   ├── controller/
│   │   │   │   ├── AlbumController.java
│   │   │   │   ├── AuditController.java
│   │   │   │   └── LaminaController.java
│   │   │   ├── dto/
│   │   │   │   ├── AlbumRequestDTO.java
│   │   │   │   ├── AlbumResponseDTO.java
│   │   │   │   ├── LaminaLoteRequestDTO.java
│   │   │   │   ├── LaminaRepetidaItemDTO.java
│   │   │   │   ├── LaminaRequestDTO.java
│   │   │   │   ├── LaminaResponseDTO.java
│   │   │   │   ├── LaminasFaltantesResponseDTO.java
│   │   │   │   └── LaminasRepetidasResponseDTO.java
│   │   │   ├── exception/
│   │   │   │   ├── BusinessValidationException.java
│   │   │   │   ├── GlobalExceptionHandler.java
│   │   │   │   └── ResourceNotFoundException.java
│   │   │   ├── entity/
│   │   │   │   ├── Album.java
│   │   │   │   ├── Auditable.java
│   │   │   │   ├── AuditLog.java
│   │   │   │   └── Lamina.java
│   │   │   ├── repository/
│   │   │   │   ├── AlbumRepository.java
│   │   │   │   ├── AuditLogRepository.java
│   │   │   │   └── LaminaRepository.java
│   │   │   └── service/
│   │   │       ├── AlbumService.java
│   │   │       ├── AuditService.java
│   │   │       ├── LaminaService.java
│   │   │       └── impl/
│   │   │           ├── AlbumServiceImpl.java
│   │   │           └── LaminaServiceImpl.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
│       ├── java/cl/ipss/albumlaminas/
│       │   └── AlbumLaminaIntegrationTest.java
│       └── resources/
│           └── application-test.properties
└── target/  # generado por Maven; no se versiona
```

---

## 🎯 3. Correspondencia con la Rúbrica del Examen Transversal

- **Indicador 1 (Configuración y Conexión MySQL):** Proyecto Maven configurado con `spring-boot-starter-web`, `data-jpa`, `validation` y `mysql-connector-j`. `application.properties` externaliza credenciales con variables de entorno (`.env.example`), afina el pool **HikariCP** y desactiva `open-in-view` (`false`).
- **Indicador 2 (Modelo de Datos y API REST):** Entidades `Album` y `Lamina` con relación `@OneToMany` / `@ManyToOne(fetch = FetchType.LAZY)`, restricción única `(album_id, numero)`, CRUD completo y carga opcional de fotos con `MultipartFile`.
- **Indicador 3 (Funcionalidades Especiales y Capas):** Carga masiva por lote (`/lote`), cálculo de faltantes (`/faltantes`) y repetidas (`/repetidas`), con interfaces de servicio, `@Transactional(readOnly = true)` por defecto y `@Transactional(rollbackFor = Exception.class)` en escrituras.
- **Indicador 4 (Validaciones y Auditoría):** Validaciones en DTOs + reglas de dominio + `GlobalExceptionHandler`, auditoría automática (`Auditable` con `@Version` y `AuditorAware` leyendo header `X-Usuario`) y bitácora en tiempo real (`audit_logs`).
- **Indicador 5 (Documentación e Informe):** Documentación de API, plan de pruebas con screenshots y guía de informe en `/docs`.

---

## 🗄️ 4. Modelo Entidad-Relación

```mermaid
erDiagram
    ALBUM ||--o{ LAMINA : "contiene (1:N)"
    ALBUM {
        bigint id PK
        varchar nombre UK
        varchar imagen
        date fecha_lanzamiento
        varchar tipo_laminas
        int total_laminas_esperadas
        timestamp fecha_creacion
        timestamp fecha_modificacion
        varchar creado_por
        varchar modificado_por
        bigint version
    }
    LAMINA {
        bigint id PK
        bigint album_id FK
        int numero
        varchar nombre
        varchar tipo
        int cantidad
        varchar foto_ruta
        timestamp fecha_creacion
        timestamp fecha_modificacion
        varchar creado_por
        varchar modificado_por
        bigint version
    }
    AUDIT_LOG {
        bigint id PK
        varchar entidad
        bigint entidad_id
        varchar accion
        varchar detalle
        varchar usuario
        timestamp fecha_hora
    }
```

---

## 🚀 5. Requisitos y Ejecución del Proyecto

### Prerrequisitos
- **Java:** JDK 17 (LTS) o superior.
- **IDE:** IntelliJ IDEA Community o VS Code con Extension Pack for Java.
- **Base de datos:** MySQL 8+ (local, XAMPP/Laragon o contenedor Docker).
- **Cliente REST:** Postman (para pruebas manuales y capturas del informe).

### Opción rápida con Docker (MySQL 8)
```powershell
docker run -d --name album-laminas-mysql `
  -e MYSQL_DATABASE=album_laminas_db `
  -e MYSQL_ROOT_PASSWORD=tu_clave_local `
  -p 127.0.0.1:3306:3306 `
  mysql:8.0
```

### Variables de entorno y arranque
1. Copia `.env.example` como guía y define `DB_USERNAME` y `DB_PASSWORD` si tu MySQL usa contraseña.
2. Ejecuta `AlbumLaminasApplication.java` desde tu IDE o mediante Maven:
   ```bash
   mvn spring-boot:run
   ```
3. La API quedará disponible en `http://localhost:8080/api`.

---

## 🧪 6. Pruebas Automatizadas (JUnit 5 + MockMvc)

Para ejecutar la suite de pruebas de integración aisladas (sobre base H2 en modo compatible con MySQL, sin requerir MySQL encendido):

```bash
mvn test
```

Las pruebas en `AlbumLaminaIntegrationTest.java` verifican:
- Creación de álbum con usuario auditor (`X-Usuario`).
- Validación de entrada (`400 Bad Request` con detalle por campo).
- Carga masiva por lote, subida de foto (`MockMultipartFile`), cálculo de faltantes, cálculo de repetidas y persistencia en `audit_logs` tras eliminación.

---

## 📚 7. Documentación Complementaria (`/docs`)

- [`docs/API_DOCUMENTACION.md`](docs/API_DOCUMENTACION.md): Endpoints completos con Request y Response de ejemplo.
- [`docs/PLAN_DE_PRUEBAS.md`](docs/PLAN_DE_PRUEBAS.md): Plan de pruebas paso a paso en Postman y lista de screenshots para el informe.
- [`docs/ESTRUCTURA_INFORME_IPSS.md`](docs/ESTRUCTURA_INFORME_IPSS.md): Estructura y contenido completo del informe Word/PDF (incluyendo comparativa SQL vs NoSQL).

---

## 👥 8. Integrantes del Equipo

- **Daniel Barrera Lisperguer**
- **Matías Ramírez Ponce**
- **Ignacio Leiva Cordero**
