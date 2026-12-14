package cl.ipss.albumlaminas.controller;

import cl.ipss.albumlaminas.dto.AlbumRequestDTO;
import cl.ipss.albumlaminas.dto.AlbumResponseDTO;
import cl.ipss.albumlaminas.service.AlbumService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST para las operaciones CRUD sobre albumes de laminas.
 */
@RestController
@RequestMapping("/api/albums")
public class AlbumController {

    private final AlbumService albumService;

    public AlbumController(AlbumService albumService) {
        this.albumService = albumService;
    }

    @PostMapping
    public ResponseEntity<AlbumResponseDTO> crear(@Valid @RequestBody AlbumRequestDTO request) {
        return new ResponseEntity<>(albumService.crear(request), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<AlbumResponseDTO>> listarTodos() {
        return ResponseEntity.ok(albumService.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AlbumResponseDTO> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(albumService.obtenerPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AlbumResponseDTO> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody AlbumRequestDTO request) {
        return ResponseEntity.ok(albumService.actualizar(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        albumService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
