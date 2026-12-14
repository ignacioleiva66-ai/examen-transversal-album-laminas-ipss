package cl.ipss.albumlaminas.service;

import cl.ipss.albumlaminas.dto.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * Interfaz de servicio para la gestion de laminas, carga masiva,
 * carga opcional de foto y reportes de faltantes y repetidas.
 */
public interface LaminaService {

    LaminaResponseDTO crear(Long albumId, LaminaRequestDTO request);

    List<LaminaResponseDTO> crearLote(Long albumId, LaminaLoteRequestDTO request);

    List<LaminaResponseDTO> listarPorAlbum(Long albumId);

    LaminaResponseDTO obtenerPorId(Long id);

    LaminaResponseDTO actualizar(Long id, LaminaRequestDTO request);

    void eliminar(Long id);

    LaminaResponseDTO subirFoto(Long id, MultipartFile archivo);

    LaminasFaltantesResponseDTO obtenerFaltantes(Long albumId);

    LaminasRepetidasResponseDTO obtenerRepetidas(Long albumId);
}
