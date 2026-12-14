package cl.ipss.albumlaminas.service;

import cl.ipss.albumlaminas.dto.AlbumRequestDTO;
import cl.ipss.albumlaminas.dto.AlbumResponseDTO;

import java.util.List;

/**
 * Interfaz de servicio para la gestion de albumes.
 */
public interface AlbumService {

    AlbumResponseDTO crear(AlbumRequestDTO request);

    List<AlbumResponseDTO> listarTodos();

    AlbumResponseDTO obtenerPorId(Long id);

    AlbumResponseDTO actualizar(Long id, AlbumRequestDTO request);

    void eliminar(Long id);
}
