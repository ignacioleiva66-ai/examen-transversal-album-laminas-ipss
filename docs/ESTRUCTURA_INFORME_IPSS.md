# Estructura y Guía de Contenido del Informe (Examen Transversal IPSS)

## Requisitos de Formato (Obligatorios)
- **Archivo:** Word (`.docx`) exportado a PDF (`.pdf`) para evitar desconfiguración de tablas o imágenes.
- **Nombre del archivo:** `EXT_GRUPO_APELLIDO_NOMBRE.pdf` (y el ZIP final con proyecto completo + informe con el mismo criterio).
- **Extensión:** Mínimo 5 páginas, máximo 10 páginas (incluyendo portada).
- **Tipografía:** Arial, tamaño 12.
- **Interlineado:** 1,15 líneas.
- **Alineación:** Justificada.
- **Paginación:** Páginas numeradas.
- **Regla clave:** No dejar marcadores sin rellenar (`[Completar...]`) ni entregar solo archivos Markdown; incluir portada, índice, evidencias reales y bibliografía.

---

## Estructura Sugerida (8 a 9 páginas en total)

### Página 1: Portada
- Logo oficial del **Instituto Profesional San Sebastián (IPSS)**.
- Título: **Examen Transversal: Sistema de Gestión para Coleccionistas de Láminas de Álbumes con Spring Boot y MySQL**.
- Asignatura / Módulo.
- Nombre del Docente.
- Integrantes del Equipo:
  - Daniel Barrera Lisperguer
  - Matías Ramírez Ponce
  - Ignacio Leiva Cordero
- Fecha de entrega.

### Página 2: Índice, Introducción y Configuración (Indicador 1)
- **Índice general** con numeración de páginas.
- **Introducción:** Descripción del problema de gestión para coleccionistas de álbumes y láminas, y resumen de la solución API REST.
- **Herramientas:** Java 17 LTS, Spring Boot 3.3.5, Maven, Spring Data JPA, MySQL 8, HikariCP, JUnit 5 y Postman.
- **Configuración (`pom.xml` y `application.properties`):** Explicación de dependencias, externalización de credenciales mediante variables de entorno (`.env.example`), afinamiento del pool **HikariCP** (`maximum-pool-size=10`, `minimum-idle=2`, `auto-commit=false`) y `spring.jpa.open-in-view=false`.

### Página 3: Análisis SGBD (SQL vs NoSQL) y Modelo de Datos (Indicador 2)
- **Comparativa técnica SQL vs NoSQL:**

| Criterio Técnico | Base Relacional (MySQL — Elegida) | Base NoSQL (ej. MongoDB) |
|---|---|---|
| **Modelo y Esquema** | Esquema fijo normalizado (`albums` y `laminas` con FK y `UNIQUE(album_id, numero)`). | Documentos JSON flexibles sin integridad referencial nativa. |
| **Propiedades ACID** | Transacciones ACID estrictas (`@Transactional(rollbackFor = Exception.class)`). | Consistencia eventual o transaccionalidad limitada por documento. |
| **Integridad Referencial** | Claves foráneas y cascadas garantizadas por el motor (`1:N`). | Responsabilidad delegada a la aplicación. |
| **Justificación** | Ideal para relaciones estrictas Álbum-Lámina, conteo exacto de inventario y cero duplicidad de números. | Útil para bitácoras desacopladas o catálogos heterogéneos. |

- **Diagrama Entidad-Relación** (pegar imagen del `erDiagram` de `README.md`) y explicación de `Album`, `Lamina` (con carga opcional de foto vía `MultipartFile`) y `AuditLog`.
- **Tabla resumen de endpoints CRUD** de Álbumes y Láminas.

### Página 4: Funcionalidades Especiales y Separación de Capas (Indicador 3)
- Explicación de la arquitectura en capas (`Controller -> Service -> Repository -> Entity`).
- Explicación de la carga masiva por lote (`POST /api/albums/{albumId}/laminas/lote`) con consolidación automática de cantidades.
- Explicación del algoritmo de láminas faltantes (`1..totalLaminasEsperadas`) y repetidas (`cantidad > 1`, `cantidadRepetidas = cantidad - 1`).
- Demarcación transaccional (`@Transactional(readOnly = true)` por defecto y `rollbackFor = Exception.class` en escritura).

### Página 5: Validaciones Avanzadas y Auditoría en Tiempo Real (Indicador 4)
- **Validaciones:** Jakarta Bean Validation en DTOs (`@NotBlank`, `@Min`, `@PastOrPresent`, `@Valid`) + validaciones de dominio en servicios + `GlobalExceptionHandler` (`@RestControllerAdvice`).
- **Auditoría doble:**
  1. Superclase `@MappedSuperclass` `Auditable` con `@EnableJpaAuditing`, `AuditorAware` (header `X-Usuario`) y bloqueo optimista (`@Version`).
  2. Bitácora persistente `audit_logs` (`AuditService`) que conserva el historial completo (`CREATE`, `BATCH_CREATE`, `UPLOAD_FOTO`, `UPDATE`, `DELETE`) incluso si se elimina un registro físicamente.

### Páginas 6 - 8: Pruebas de la API, JUnit 5 y Evidencias (Indicador 5)
- Captura de la ejecución exitosa de `mvn test` (JUnit 5 + MockMvc).
- Capturas de pantalla numeradas del `PLAN_DE_PRUEBAS.md` (Pruebas 1 a 11 en Postman y MySQL), cada una con su título y descripción breve del resultado obtenido.

### Página 9: Conclusiones y Bibliografía
- **Conclusiones:** Logros técnicos alcanzados respecto a los 4 Resultados de Aprendizaje del curso.
- **Bibliografía:** Documentación oficial de Spring Boot 3.3, Spring Data JPA, Hibernate ORM, Jakarta Bean Validation y MySQL 8.0 Reference Manual.
