# Sistema de Gestión para Coleccionistas de Láminas de Álbumes (IPSS)

Proyecto completo desarrollado en **Java 17** y **Spring Boot 3.3.5** con **Spring Data JPA**, **MySQL**, **Bean Validation** y **Auditoría en tiempo real**, para el **Examen Transversal** del **Instituto Profesional San Sebastián (IPSS)**.

---

## 1. Requisitos previos (Instalación desde cero)

1. **Java JDK 17 (LTS)**:
   - Descargar desde [Adoptium Temurin JDK 17](https://adoptium.net/).
   - Instalar y verificar en consola con `java -version`.
2. **IDE recomendado**:
   - **IntelliJ IDEA Community Edition** (recomendado) o **Visual Studio Code** con *Extension Pack for Java* y *Spring Boot Extension Pack*.
3. **MySQL 8+ (o XAMPP / Laragon con MySQL)**:
   - Iniciar el servicio MySQL en el puerto `3306`.
   - Usuario por defecto configurado en `application.properties`: `root` (sin contraseña, editable según tu entorno).
   - La base de datos `album_laminas_db` se creará automáticamente al iniciar la aplicación gracias a `createDatabaseIfNotExist=true`.
4. **Postman** (para probar los endpoints de la API REST y capturar los screenshots del informe).

---

## 2. Cómo ejecutar el proyecto

1. Clonar este repositorio o descomprimir la carpeta del proyecto.
2. Abrir la carpeta `album-laminas-ipss` en IntelliJ IDEA (como proyecto Maven).
3. Esperar a que Maven descargue las dependencias definidas en `pom.xml`.
4. Verificar credenciales de MySQL en `src/main/resources/application.properties`.
5. Ejecutar la clase principal `AlbumLaminasApplication.java`.
6. La API quedará disponible en `http://localhost:8080`.

---

## 3. Documentación incluida en `/docs`

- [`docs/API_DOCUMENTACION.md`](docs/API_DOCUMENTACION.md): Listado completo de endpoints con Request y Response de ejemplo.
- [`docs/PLAN_DE_PRUEBAS.md`](docs/PLAN_DE_PRUEBAS.md): Plan de pruebas paso a paso con los screenshots exactos requeridos para el informe.
- [`docs/ESTRUCTURA_INFORME_IPSS.md`](docs/ESTRUCTURA_INFORME_IPSS.md): Contenido y formato exacto del informe final (Word/PDF, Arial 12, interlineado 1,15, 5 a 10 páginas).
