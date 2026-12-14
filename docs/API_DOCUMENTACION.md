# Documentación de la API REST - Álbumes y Láminas

URL Base: `http://localhost:8080/api`  
Header opcional de auditoría: `X-Usuario: nombre.alumno` (si se omite, registra `sistema-ipss`).

---

## 1. Gestión de Álbumes (`/api/albums`)

### 1.1 Crear Álbum
- **Método y URL:** `POST /api/albums`
- **Request (JSON):**
```json
{
  "nombre": "Mundial Qatar 2022",
  "imagen": "https://ejemplo.com/portada-qatar.jpg",
  "fechaLanzamiento": "2022-08-24",
  "tipoLaminas": "Normales, Holograficas, Especiales",
  "totalLaminasEsperadas": 100
}
```
- **Response (`201 Created`):**
```json
{
  "id": 1,
  "nombre": "Mundial Qatar 2022",
  "imagen": "https://ejemplo.com/portada-qatar.jpg",
  "fechaLanzamiento": "2022-08-24",
  "tipoLaminas": "Normales, Holograficas, Especiales",
  "totalLaminasEsperadas": 100,
  "totalLaminasRegistradas": 0,
  "fechaCreacion": "2026-12-14T20:35:00",
  "fechaModificacion": "2026-12-14T20:35:00",
  "creadoPor": "sistema-ipss",
  "modificadoPor": "sistema-ipss"
}
```

### 1.2 Listar todos los Álbumes
- **Método y URL:** `GET /api/albums`
- **Response (`200 OK`):** Lista JSON de álbumes.

### 1.3 Obtener Álbum por ID
- **Método y URL:** `GET /api/albums/{id}`
- **Response (`200 OK`):** Objeto JSON del álbum.

### 1.4 Actualizar Álbum
- **Método y URL:** `PUT /api/albums/{id}`
- **Request (JSON):** Mismo formato que `POST /api/albums`.
- **Response (`200 OK`):** Objeto JSON actualizado.

### 1.5 Eliminar Álbum
- **Método y URL:** `DELETE /api/albums/{id}`
- **Response (`204 No Content`):** Sin cuerpo.

---

## 2. Gestión de Láminas (`/api/laminas` y `/api/albums/{albumId}/laminas`)

### 2.1 Crear una Lámina en un Álbum
- **Método y URL:** `POST /api/albums/{albumId}/laminas`
- **Request (JSON):**
```json
{
  "numero": 10,
  "nombre": "Lionel Messi",
  "tipo": "Holografica",
  "cantidad": 3
}
```
- **Response (`201 Created`):**
```json
{
  "id": 1,
  "albumId": 1,
  "albumNombre": "Mundial Qatar 2022",
  "numero": 10,
  "nombre": "Lionel Messi",
  "tipo": "Holografica",
  "cantidad": 3,
  "cantidadRepetidas": 2,
  "estado": "REPETIDA",
  "fotoRuta": null,
  "fechaCreacion": "2026-12-14T20:36:00",
  "fechaModificacion": "2026-12-14T20:36:00",
  "creadoPor": "sistema-ipss",
  "modificadoPor": "sistema-ipss"
}
```

### 2.2 Carga Masiva (Listado de Láminas por Lote)
- **Método y URL:** `POST /api/albums/{albumId}/laminas/lote`
- **Request (JSON):**
```json
{
  "laminas": [
    { "numero": 1, "nombre": "Logo FIFA", "tipo": "Especial", "cantidad": 1 },
    { "numero": 7, "nombre": "Cristiano Ronaldo", "tipo": "Normal", "cantidad": 4 },
    { "numero": 10, "nombre": "Lionel Messi", "tipo": "Holografica", "cantidad": 1 }
  ]
}
```
- **Response (`201 Created`):** Lista de láminas creadas/actualizadas (si un número ya existía, suma la cantidad).

### 2.3 Subir Foto Opcional a una Lámina
- **Método y URL:** `POST /api/laminas/{id}/foto`
- **Content-Type:** `multipart/form-data`
- **Campo Form-Data:** `archivo` (tipo File, `.jpg`, `.jpeg`, `.png` o `.webp`, máx. 5 MB).
- **Response (`200 OK`):** Objeto de la lámina con `fotoRuta` actualizada.

### 2.4 Listar Láminas de un Álbum
- **Método y URL:** `GET /api/albums/{albumId}/laminas`
- **Response (`200 OK`):** Lista ordenada por número de lámina.

### 2.5 Obtener Lámina por ID / Actualizar / Eliminar
- `GET /api/laminas/{id}`
- `PUT /api/laminas/{id}`
- `DELETE /api/laminas/{id}`

---

## 3. Funcionalidades Especiales de Seguimiento

### 3.1 Consultar Láminas Faltantes
- **Método y URL:** `GET /api/albums/{albumId}/laminas/faltantes`
- **Response (`200 OK`):**
```json
{
  "albumId": 1,
  "albumNombre": "Mundial Qatar 2022",
  "totalLaminasEsperadas": 100,
  "totalFaltantes": 97,
  "numerosFaltantes": [2, 3, 4, 5, 6, 8, 9, ...]
}
```

### 3.2 Consultar Láminas Repetidas (con cantidad por cada una)
- **Método y URL:** `GET /api/albums/{albumId}/laminas/repetidas`
- **Response (`200 OK`):**
```json
{
  "albumId": 1,
  "albumNombre": "Mundial Qatar 2022",
  "totalLaminasDistintasRepetidas": 2,
  "totalCopiasRepetidas": 6,
  "repetidas": [
    {
      "laminaId": 2,
      "numero": 7,
      "nombre": "Cristiano Ronaldo",
      "tipo": "Normal",
      "cantidadTotal": 4,
      "cantidadRepetidas": 3
    },
    {
      "laminaId": 1,
      "numero": 10,
      "nombre": "Lionel Messi",
      "tipo": "Holografica",
      "cantidadTotal": 4,
      "cantidadRepetidas": 3
    }
  ]
}
```

---

## 4. Auditoría en Tiempo Real

- **Listar toda la bitácora:** `GET /api/auditoria`
- **Filtrar por entidad (`ALBUM` o `LAMINA`):** `GET /api/auditoria/{entidad}`
