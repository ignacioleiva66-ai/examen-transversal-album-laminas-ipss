# Plan de Pruebas y Capturas de Pantalla (Screenshots) para el Informe

Realizar estas pruebas en orden usando **Postman** (con la aplicación ejecutándose en `http://localhost:8080` y MySQL activo).  
Cada prueba indica el **screenshot exacto** que debes pegar en el informe Word/PDF.

| N° | Caso de Prueba | Método y Endpoint | Qué validar | Screenshot a tomar |
|---|---|---|---|---|
| 1 | Inicio y conexión MySQL | Consola del IDE + MySQL Workbench | Tablas `albums`, `laminas` y `audit_logs` creadas | Captura de consola Spring Boot iniciada sin errores (`Started AlbumLaminasApplication`) y esquema en MySQL |
| 2 | Crear álbum válido | `POST /api/albums` | Respuesta `201 Created` con campos de auditoría | Captura de Postman mostrando Request JSON y Response `201` |
| 3 | Validación de datos (error controlado) | `POST /api/albums` (nombre vacío o fecha futura) | Respuesta `400 Bad Request` con detalle por campo | Captura de Postman mostrando el JSON de error de `GlobalExceptionHandler` |
| 4 | Listar y consultar álbum | `GET /api/albums` y `GET /api/albums/1` | Respuesta `200 OK` | Captura de Postman con el listado de álbumes |
| 5 | Crear lámina individual | `POST /api/albums/1/laminas` | Respuesta `201 Created` con estado (`OBTENIDA` o `REPETIDA`) | Captura de Postman mostrando Request y Response `201` |
| 6 | Carga masiva por lote | `POST /api/albums/1/laminas/lote` | Inserta nuevas y suma cantidad en repetidas | Captura de Postman enviando el arreglo `laminas` y respuesta `201` |
| 7 | Carga opcional de foto | `POST /api/laminas/1/foto` (`form-data`) | Respuesta `200 OK` con `fotoRuta` generada | Captura de Postman en pestaña `Body -> form-data` con el archivo adjunto y respuesta `200` |
| 8 | Listado de láminas faltantes | `GET /api/albums/1/laminas/faltantes` | Lista exacta de números faltantes y total | Captura de Postman mostrando `totalFaltantes` y `numerosFaltantes` |
| 9 | Listado de láminas repetidas | `GET /api/albums/1/laminas/repetidas` | Muestra `cantidadTotal` y `cantidadRepetidas` por lámina | Captura de Postman mostrando el detalle de repetidas |
| 10 | Actualizar y eliminar lámina/álbum | `PUT /api/laminas/1` y `DELETE /api/laminas/1` | `200 OK` al actualizar y `204 No Content` al eliminar | Captura de Postman mostrando la actualización y eliminación |
| 11 | Auditoría en tiempo real | `GET /api/auditoria` | Registro cronológico de `CREATE`, `BATCH_CREATE`, `UPLOAD_FOTO`, `UPDATE`, `DELETE` | Captura de Postman mostrando la bitácora de `audit_logs` |
