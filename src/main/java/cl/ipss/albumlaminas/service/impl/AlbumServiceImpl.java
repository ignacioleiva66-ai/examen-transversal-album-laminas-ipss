package cl.ipss.albumlaminas.service.impl;

import cl.ipss.albumlaminas.dto.AlbumRequestDTO;
import cl.ipss.albumlaminas.dto.AlbumResponseDTO;
import cl.ipss.albumlaminas.entity.Album;
import cl.ipss.albumlaminas.exception.BusinessValidationException;
import cl.ipss.albumlaminas.exception.ResourceNotFoundException;
import cl.ipss.albumlaminas.repository.AlbumRepository;
import cl.ipss.albumlaminas.service.AlbumService;
import cl.ipss.albumlaminas.service.AuditService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Implementacion de la logica de negocio para la gestion de albumes.
 */
@Service
@Transactional(readOnly = true)
public class AlbumServiceImpl implements AlbumService {

    private final AlbumRepository albumRepository;
    private final AuditService auditService;

    public AlbumServiceImpl(AlbumRepository albumRepository, AuditService auditService) {
        this.albumRepository = albumRepository;
        this.auditService = auditService;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public AlbumResponseDTO crear(AlbumRequestDTO request) {
        if (albumRepository.existsByNombreIgnoreCase(request.getNombre().trim())) {
            throw new BusinessValidationException(
                    "Ya existe un album registrado con el nombre: " + request.getNombre());
        }

        Album album = new Album();
        aplicarDatos(album, request);
        Album guardado = albumRepository.save(album);

        auditService.registrar("ALBUM", guardado.getId(), "CREATE",
                "Album creado: " + guardado.getNombre() + " (esperadas: " + guardado.getTotalLaminasEsperadas() + ")");

        return mapToResponse(guardado);
    }

    @Override
    @Transactional(readOnly = true)
    public List<AlbumResponseDTO> listarTodos() {
        return albumRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public AlbumResponseDTO obtenerPorId(Long id) {
        return mapToResponse(buscarAlbumOrThrow(id));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public AlbumResponseDTO actualizar(Long id, AlbumRequestDTO request) {
        Album album = buscarAlbumOrThrow(id);

        String nuevoNombre = request.getNombre().trim();
        if (!album.getNombre().equalsIgnoreCase(nuevoNombre)
                && albumRepository.existsByNombreIgnoreCase(nuevoNombre)) {
            throw new BusinessValidationException(
                    "Ya existe otro album con el nombre: " + nuevoNombre);
        }

        aplicarDatos(album, request);
        Album actualizado = albumRepository.save(album);

        auditService.registrar("ALBUM", actualizado.getId(), "UPDATE",
                "Album actualizado: " + actualizado.getNombre());

        return mapToResponse(actualizado);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void eliminar(Long id) {
        Album album = buscarAlbumOrThrow(id);
        String nombre = album.getNombre();
        albumRepository.delete(album);

        auditService.registrar("ALBUM", id, "DELETE", "Album eliminado: " + nombre);
    }

    private Album buscarAlbumOrThrow(Long id) {
        return albumRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No se encontro el album con ID: " + id));
    }

    private void aplicarDatos(Album album, AlbumRequestDTO request) {
        album.setNombre(request.getNombre().trim());
        album.setImagen(request.getImagen());
        album.setFechaLanzamiento(request.getFechaLanzamiento());
        album.setTipoLaminas(request.getTipoLaminas().trim());
        album.setTotalLaminasEsperadas(request.getTotalLaminasEsperadas());
    }

    private AlbumResponseDTO mapToResponse(Album album) {
        AlbumResponseDTO dto = new AlbumResponseDTO();
        dto.setId(album.getId());
        dto.setNombre(album.getNombre());
        dto.setImagen(album.getImagen());
        dto.setFechaLanzamiento(album.getFechaLanzamiento());
        dto.setTipoLaminas(album.getTipoLaminas());
        dto.setTotalLaminasEsperadas(album.getTotalLaminasEsperadas());
        dto.setTotalLaminasRegistradas(album.getLaminas() != null ? album.getLaminas().size() : 0);
        dto.setFechaCreacion(album.getFechaCreacion());
        dto.setFechaModificacion(album.getFechaModificacion());
        dto.setCreadoPor(album.getCreadoPor());
        dto.setModificadoPor(album.getModificadoPor());
        return dto;
    }
}
