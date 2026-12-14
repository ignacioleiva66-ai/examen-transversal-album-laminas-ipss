package cl.ipss.albumlaminas;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Pruebas de integracion con JUnit 5 y MockMvc sobre base H2 en modo MySQL.
 * Valida CRUD completo, carga por lote, foto opcional, faltantes, repetidas,
 * validaciones de negocio y auditoria en tiempo real.
 */
@SpringBootTest
@AutoConfigureMockMvc
@TestPropertySource(locations = "classpath:application-test.properties")
class AlbumLaminaIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    @DisplayName("Flujo completo: CRUD Album, Lote de Laminas, Foto, Faltantes, Repetidas y Auditoria")
    void flujoCompletoAlbumYLaminas() throws Exception {
        // 1. Crear album valido con usuario auditor en header X-Usuario
        String albumJson = """
                {
                  "nombre": "Copa America 2024",
                  "imagen": "https://ejemplo.cl/copa2024.png",
                  "fechaLanzamiento": "2024-06-01",
                  "tipoLaminas": "Normales, Holograficas",
                  "totalLaminasEsperadas": 5
                }
                """;

        MvcResult albumResult = mockMvc.perform(post("/api/albums")
                        .header("X-Usuario", "daniel.barrera")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(albumJson))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.nombre").value("Copa America 2024"))
                .andExpect(jsonPath("$.creadoPor").value("daniel.barrera"))
                .andReturn();

        JsonNode albumNode = objectMapper.readTree(albumResult.getResponse().getContentAsString());
        long albumId = albumNode.get("id").asLong();

        // 2. Carga masiva por lote (laminas 1 y 3)
        String loteJson = """
                {
                  "laminas": [
                    { "numero": 1, "nombre": "Logo Torneo", "tipo": "Holografica", "cantidad": 1 },
                    { "numero": 3, "nombre": "Alexis Sanchez", "tipo": "Normal", "cantidad": 3 }
                  ]
                }
                """;

        MvcResult loteResult = mockMvc.perform(post("/api/albums/" + albumId + "/laminas/lote")
                        .header("X-Usuario", "ignacio.leiva")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(loteJson))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$", hasSize(2)))
                .andReturn();

        JsonNode loteNode = objectMapper.readTree(loteResult.getResponse().getContentAsString());
        long laminaId = loteNode.get(0).get("id").asLong();

        // 3. Subir foto opcional a la lamina #1
        MockMultipartFile foto = new MockMultipartFile(
                "archivo", "logo.png", MediaType.IMAGE_PNG_VALUE, "contenido-imagen".getBytes());

        mockMvc.perform(multipart("/api/laminas/" + laminaId + "/foto")
                        .file(foto)
                        .header("X-Usuario", "matias.ramirez"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.fotoRuta", containsString("lamina_" + laminaId)));

        // 4. Consultar laminas faltantes (de 5 esperadas faltan 2, 4 y 5)
        mockMvc.perform(get("/api/albums/" + albumId + "/laminas/faltantes"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.totalFaltantes").value(3))
                .andExpect(jsonPath("$.numerosFaltantes", contains(2, 4, 5)));

        // 5. Consultar laminas repetidas (lamina #3 tiene 3 en total -> 2 repetidas)
        mockMvc.perform(get("/api/albums/" + albumId + "/laminas/repetidas"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.totalLaminasDistintasRepetidas").value(1))
                .andExpect(jsonPath("$.totalCopiasRepetidas").value(2))
                .andExpect(jsonPath("$.repetidas[0].numero").value(3))
                .andExpect(jsonPath("$.repetidas[0].cantidadRepetidas").value(2));

        // 6. Eliminar lamina #1 y verificar que la bitacora de auditoria conserva el historial
        mockMvc.perform(delete("/api/laminas/" + laminaId)
                        .header("X-Usuario", "daniel.barrera"))
                .andExpect(status().isNoContent());

        mockMvc.perform(get("/api/auditoria"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[*].accion", hasItems("CREATE", "BATCH_CREATE", "UPLOAD_FOTO", "DELETE")));
    }

    @Test
    @DisplayName("Validacion: rechaza album con datos invalidos y devuelve 400 detallado")
    void rechazaAlbumInvalido() throws Exception {
        String albumInvalido = """
                {
                  "nombre": "",
                  "fechaLanzamiento": "2099-01-01",
                  "tipoLaminas": "",
                  "totalLaminasEsperadas": 0
                }
                """;

        mockMvc.perform(post("/api/albums")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(albumInvalido))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Datos de entrada invalidos"))
                .andExpect(jsonPath("$.detalles.nombre").exists())
                .andExpect(jsonPath("$.detalles.totalLaminasEsperadas").exists());
    }
}
