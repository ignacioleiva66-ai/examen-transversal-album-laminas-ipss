# Estructura y Guía de Contenido del Informe (Examen Transversal IPSS)

## Requisitos de Formato (Obligatorios)
- **Archivo:** Word (`.docx`) convertido a PDF (`.pdf`) para evitar desconfiguración de tablas o imágenes.
- **Nombre del archivo:** `EXT_GRUPO_APELLIDO_NOMBRE.pdf` (y el ZIP final con proyecto + informe con el mismo criterio).
- **Extensión:** Mínimo 5 páginas, máximo 10 páginas (incluyendo portada).
- **Tipografía:** Arial, tamaño 12.
- **Interlineado:** 1,15 líneas.
- **Alineación:** Justificada.
- **Paginación:** Páginas numeradas.

---

## Estructura Sugerida (7 a 9 páginas en total)

### Página 1: Portada
- Logo oficial del **Instituto Profesional San Sebastián (IPSS)**.
- Título: **Examen Transversal: Sistema de Gestión para Coleccionistas de Láminas de Álbumes con Spring Boot y MySQL**.
- Asignatura / Módulo.
- Nombre del Docente.
- Nombre completo del/los estudiante(s) y grupo.
- Fecha de entrega.

### Página 2: Introducción y Arquitectura del Proyecto (Indicador 1)
- Breve descripción del problema resuelto (gestión de álbumes, láminas faltantes, repetidas y fotos).
- Herramientas utilizadas: Java 17, Spring Boot 3.3.5, Maven, Spring Data JPA, MySQL 8, Postman.
- Explicación de la configuración en `pom.xml` y `application.properties` (captura de pantalla de ambos archivos y de la consola al arrancar).
- Explicación de la arquitectura en capas (`Controller -> Service -> Repository -> Entity`).

### Páginas 3 - 4: Modelo de Datos y API REST (Indicador 2)
- Explicación de las entidades `Album` y `Lamina` y su relación `1:N` (`@OneToMany` / `@ManyToOne`) con clave única `(album_id, numero)`.
- Tabla resumen de los endpoints CRUD de Álbumes y Láminas.
- Explicación de cómo se implementó la carga opcional de foto (`MultipartFile`).

### Página 5: Funcionalidades Especiales de Láminas (Indicador 3)
- Explicación del algoritmo de carga masiva por lote (`crearLote`) y suma automática de repetidas.
- Explicación del cálculo de láminas faltantes (`1..totalLaminasEsperadas` sin stock).
- Explicación del cálculo de láminas repetidas (`cantidad > 1`, `cantidadRepetidas = cantidad - 1`).

### Página 6: Validaciones Avanzadas y Auditoría en Tiempo Real (Indicador 4)
- Explicación de Jakarta Bean Validation en DTOs (`@NotBlank`, `@Min`, `@PastOrPresent`, etc.).
- Explicación de `GlobalExceptionHandler` (`@RestControllerAdvice`) y excepciones personalizadas (`ResourceNotFoundException`, `BusinessValidationException`).
- Explicación de la auditoría automática (`Auditable` + `AuditingConfig` con `@EnableJpaAuditing`) y la bitácora en tiempo real (`AuditLog` + `AuditService`).

### Páginas 7 - 8: Pruebas de la API y Evidencias (Indicador 5)
- Pegar aquí las capturas de pantalla numeradas del `PLAN_DE_PRUEBAS.md` (Pruebas 1 a 11), cada una con una breve descripción de 2 líneas explicando el resultado obtenido.

### Página 9: Conclusiones
- Síntesis de los aprendizajes logrados (patrón MVC/capas, JPA, validaciones, auditoría y documentación REST).
