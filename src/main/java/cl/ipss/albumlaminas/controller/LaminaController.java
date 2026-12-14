package cl.ipss.albumlaminas.controller;

import cl.ipss.albumlaminas.dto.*;
import cl.ipss.albumlaminas.service.LaminaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * Controlador REST para la gestion de laminas, carga por lote,
 * carga opcional de fotos y consultas de faltantes y repetidas.
 */
@RestController
@RequestMapping("/api")
public class LaminaController {

    private final LaminaService laminaService;

    public LaminaController(LaminaService laminaService) {
        this.laminaService = laminaService;
    }

    @PostMapping("/albums/{albumId}/laminas")
    public ResponseEntity<LaminaResponseDTO> crear(
            @PathVariable Long albumId,
            @Valid @RequestBody LaminaRequestDTO request) {
        return new ResponseEntity<>(laminaService.crear(albumId, request), HttpStatus.CREATED);
    }

    @PostMapping("/albums/{albumId}/laminas/lote")
    public ResponseEntity<List<LaminaResponseDTO>> crearLote(
            @PathVariable Long albumId,
            @Valid @RequestBody LaminaLoteRequestDTO request) {
        return new ResponseEntity<>(laminaService.crearLote(albumId, request), HttpStatus.CREATED);
    }

    @GetMapping("/albums/{albumId}/laminas")
    public ResponseEntity<List<LaminaResponseDTO>> listarPorAlbum(@PathVariable Long albumId) {
        return ResponseEntity.ok(laminaService.listarPorAlbum(albumId));
    }

    @GetMapping("/laminas/{id}")
    public ResponseEntity<LaminaResponseDTO> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(laminaService.obtenerPorId(id));
    }

    @PutMapping("/laminas/{id}")
    public ResponseEntity<LaminaResponseDTO> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody LaminaRequestDTO request) {
        return ResponseEntity.ok(laminaService.actualizar(id, request));
    }

    @DeleteMapping("/laminas/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        laminaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping(value = "/laminas/{id}/foto", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<LaminaResponseDTO> subirFoto(
            @PathVariable Long id,
            @RequestParam("archivo") MultipartFile archivo) {
        return ResponseEntity.ok(laminaService.subirFoto(id, archivo));
    }

    @GetMapping("/albums/{albumId}/laminas/faltantes")
    public ResponseEntity<LaminasFaltantesResponseDTO> obtenerFaltantes(@PathVariable Long albumId) {
        return ResponseEntity.ok(laminaService.obtenerFaltantes(albumId));
    }

    @GetMapping("/albums/{albumId}/laminas/repetidas")
    public ResponseEntity<LaminasRepetidasResponseDTO> obtenerRepetidas(@PathVariable Long albumId) {
        return ResponseEntity.ok(laminaService.obtenerRepetidas(albumId));
    }
}
