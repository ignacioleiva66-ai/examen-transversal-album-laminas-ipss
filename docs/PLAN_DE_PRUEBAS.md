# Plan de Pruebas y Evidencias (5 Capturas para el Informe)

Importa el archivo [`album-laminas-ipss.postman_collection.json`](album-laminas-ipss.postman_collection.json) en **Postman** para ejecutar las pruebas en menos de 1 minuto con la aplicación corriendo en `http://localhost:8080`.

| Caso | Prueba | Qué ejecutar | Qué capturar en el Screenshot |
|---|---|---|---|
| **1** | Arranque Spring Boot + Tablas MySQL | Ejecutar `.\mvnw.cmd spring-boot:run` y abrir MySQL Workbench | Consola mostrando `Started AlbumLaminasApplication` y las tablas `albums`, `laminas`, `audit_logs` en `album_laminas_db` |
| **2** | CRUD Álbumes + Validación 400 | `POST /api/albums` (válido -> `201`) y `POST /api/albums` (inválido -> `400`) | Captura de Postman con el JSON `201 Created` y el JSON `400 Bad Request` detallado |
| **3** | Carga Masiva + Foto Opcional | `POST /api/albums/1/laminas/lote` y `POST /api/laminas/1/foto` (`form-data`) | Captura de Postman enviando el arreglo `laminas` (`201`) y subiendo la foto (`200` con `fotoRuta`) |
| **4** | Faltantes, Repetidas y Auditoría | `GET /api/albums/1/laminas/faltantes`, `/repetidas` y `GET /api/auditoria` | Captura de Postman mostrando `numerosFaltantes`, `cantidadRepetidas` y la bitácora `audit_logs` |
| **5** | Pruebas Automatizadas JUnit 5 | Ejecutar `.\mvnw.cmd clean test` en PowerShell | Captura de la terminal mostrando `Tests run: 2, Failures: 0` y `BUILD SUCCESS` |
