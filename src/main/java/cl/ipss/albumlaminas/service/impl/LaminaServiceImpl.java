package cl.ipss.albumlaminas.service.impl;

import cl.ipss.albumlaminas.dto.*;
import cl.ipss.albumlaminas.entity.Album;
import cl.ipss.albumlaminas.entity.Lamina;
import cl.ipss.albumlaminas.exception.BusinessValidationException;
import cl.ipss.albumlaminas.exception.DuplicateResourceException;
import cl.ipss.albumlaminas.exception.ResourceNotFoundException;
import cl.ipss.albumlaminas.repository.AlbumRepository;
import cl.ipss.albumlaminas.repository.LaminaRepository;
import cl.ipss.albumlaminas.service.AuditService;
import cl.ipss.albumlaminas.service.LaminaService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.*;

/**
 * Implementacion de la logica de negocio para la gestion de laminas de un album.
 */
@Service
@Transactional(readOnly = true)
public class LaminaServiceImpl implements LaminaService {

    private static final Set<String> EXTENSIONES_PERMITIDAS = Set.of(".jpg", ".jpeg", ".png", ".webp");

    private final LaminaRepository laminaRepository;
    private final AlbumRepository albumRepository;
    private final AuditService auditService;

    @Value("${app.upload.dir:uploads/laminas}")
    private String uploadDir;

    public LaminaServiceImpl(
            LaminaRepository laminaRepository,
            AlbumRepository albumRepository,
            AuditService auditService) {
        this.laminaRepository = laminaRepository;
        this.albumRepository = albumRepository;
        this.auditService = auditService;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public LaminaResponseDTO crear(Long albumId, LaminaRequestDTO request) {
        Album album = buscarAlbumOrThrow(albumId);
        validarNumeroDentroDeAlbum(album, request.getNumero());

        if (laminaRepository.findByAlbumIdAndNumero(albumId, request.getNumero()).isPresent()) {
            throw new DuplicateResourceException(
                    "La lamina numero " + request.getNumero() + " ya existe en este album. "
                            + "Use actualizar o carga por lote para sumar unidades.");
        }

        Lamina lamina = new Lamina();
        lamina.setAlbum(album);
        aplicarDatos(lamina, request);
        Lamina guardada = laminaRepository.save(lamina);

        auditService.registrar("LAMINA", guardada.getId(), "CREATE",
                "Lamina #" + guardada.getNumero() + " (" + guardada.getNombre() + ") agregada al album " + album.getNombre());

        return mapToResponse(guardada);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public List<LaminaResponseDTO> crearLote(Long albumId, LaminaLoteRequestDTO request) {
        Album album = buscarAlbumOrThrow(albumId);
        List<LaminaResponseDTO> resultado = new ArrayList<>();

        for (LaminaRequestDTO item : request.getLaminas()) {
            validarNumeroDentroDeAlbum(album, item.getNumero());

            Optional<Lamina> existenteOpt = laminaRepository.findByAlbumIdAndNumero(albumId, item.getNumero());
            Lamina lamina;
            if (existenteOpt.isPresent()) {
                lamina = existenteOpt.get();
                lamina.setCantidad(lamina.getCantidad() + item.getCantidad());
                lamina.setNombre(item.getNombre().trim());
                lamina.setTipo(item.getTipo().trim());
                if (item.getFotoRuta() != null && !item.getFotoRuta().isBlank()) {
                    lamina.setFotoRuta(item.getFotoRuta());
                }
            } else {
                lamina = new Lamina();
                lamina.setAlbum(album);
                aplicarDatos(lamina, item);
            }

            Lamina guardada = laminaRepository.save(lamina);
            resultado.add(mapToResponse(guardada));
        }

        auditService.registrar("LAMINA", albumId, "BATCH_CREATE",
                "Carga masiva de " + resultado.size() + " laminas en album " + album.getNombre());

        return resultado;
    }

    @Override
    @Transactional(readOnly = true)
    public List<LaminaResponseDTO> listarPorAlbum(Long albumId) {
        buscarAlbumOrThrow(albumId);
        return laminaRepository.findByAlbumIdOrderByNumeroAsc(albumId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public LaminaResponseDTO obtenerPorId(Long id) {
        return mapToResponse(buscarLaminaOrThrow(id));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public LaminaResponseDTO actualizar(Long id, LaminaRequestDTO request) {
        Lamina lamina = buscarLaminaOrThrow(id);
        Album album = lamina.getAlbum();
        validarNumeroDentroDeAlbum(album, request.getNumero());

        if (!lamina.getNumero().equals(request.getNumero())
                && laminaRepository.findByAlbumIdAndNumero(album.getId(), request.getNumero()).isPresent()) {
            throw new DuplicateResourceException(
                    "Ya existe otra lamina con el numero " + request.getNumero() + " en este album.");
        }

        aplicarDatos(lamina, request);
        Lamina actualizada = laminaRepository.save(lamina);

        auditService.registrar("LAMINA", actualizada.getId(), "UPDATE",
                "Lamina #" + actualizada.getNumero() + " actualizada (cantidad: " + actualizada.getCantidad() + ")");

        return mapToResponse(actualizada);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void eliminar(Long id) {
        Lamina lamina = buscarLaminaOrThrow(id);
        Integer numero = lamina.getNumero();
        laminaRepository.delete(lamina);

        auditService.registrar("LAMINA", id, "DELETE", "Lamina #" + numero + " eliminada");
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public LaminaResponseDTO subirFoto(Long id, MultipartFile archivo) {
        if (archivo == null || archivo.isEmpty()) {
            throw new BusinessValidationException("Debe seleccionar un archivo de imagen valido.");
        }

        Lamina lamina = buscarLaminaOrThrow(id);
        String nombreOriginal = archivo.getOriginalFilename() != null ? archivo.getOriginalFilename() : "foto.png";
        String extension = extraerExtension(nombreOriginal);

        if (!EXTENSIONES_PERMITIDAS.contains(extension)) {
            throw new BusinessValidationException(
                    "Formato de imagen no permitido. Use: " + String.join(", ", EXTENSIONES_PERMITIDAS));
        }

        try {
            Path directorio = Paths.get(uploadDir).toAbsolutePath().normalize();
            Files.createDirectories(directorio);

            String nombreArchivo = "lamina_" + lamina.getId() + "_" + System.currentTimeMillis() + extension;
            Path destino = directorio.resolve(nombreArchivo);
            Files.copy(archivo.getInputStream(), destino, StandardCopyOption.REPLACE_EXISTING);

            lamina.setFotoRuta(uploadDir + "/" + nombreArchivo);
            Lamina guardada = laminaRepository.save(lamina);

            auditService.registrar("LAMINA", guardada.getId(), "UPLOAD_FOTO",
                    "Foto cargada para lamina #" + guardada.getNumero() + ": " + nombreArchivo);

            return mapToResponse(guardada);
        } catch (IOException ex) {
            throw new BusinessValidationException("No se pudo guardar la foto de la lamina: " + ex.getMessage());
        }
    }

    @Override
    @Transactional(readOnly = true)
    public LaminasFaltantesResponseDTO obtenerFaltantes(Long albumId) {
        Album album = buscarAlbumOrThrow(albumId);
        List<Lamina> registradas = laminaRepository.findByAlbumIdOrderByNumeroAsc(albumId);

        Map<Integer, Integer> cantidadPorNumero = new HashMap<>();
        for (Lamina l : registradas) {
            cantidadPorNumero.put(l.getNumero(), l.getCantidad());
        }

        List<Integer> faltantes = new ArrayList<>();
        for (int num = 1; num <= album.getTotalLaminasEsperadas(); num++) {
            Integer cantidad = cantidadPorNumero.getOrDefault(num, 0);
            if (cantidad <= 0) {
                faltantes.add(num);
            }
        }

        LaminasFaltantesResponseDTO response = new LaminasFaltantesResponseDTO();
        response.setAlbumId(album.getId());
        response.setAlbumNombre(album.getNombre());
        response.setTotalLaminasEsperadas(album.getTotalLaminasEsperadas());
        response.setTotalFaltantes(faltantes.size());
        response.setNumerosFaltantes(faltantes);
        return response;
    }

    @Override
    @Transactional(readOnly = true)
    public LaminasRepetidasResponseDTO obtenerRepetidas(Long albumId) {
        Album album = buscarAlbumOrThrow(albumId);
        List<Lamina> repetidasDb = laminaRepository
                .findByAlbumIdAndCantidadGreaterThanOrderByNumeroAsc(albumId, 1);

        List<LaminaRepetidaItemDTO> items = new ArrayList<>();
        int totalCopiasRepetidas = 0;

        for (Lamina l : repetidasDb) {
            int cantRep = l.getCantidad() - 1;
            totalCopiasRepetidas += cantRep;

            LaminaRepetidaItemDTO item = new LaminaRepetidaItemDTO();
            item.setLaminaId(l.getId());
            item.setNumero(l.getNumero());
            item.setNombre(l.getNombre());
            item.setTipo(l.getTipo());
            item.setCantidadTotal(l.getCantidad());
            item.setCantidadRepetidas(cantRep);
            items.add(item);
        }

        LaminasRepetidasResponseDTO response = new LaminasRepetidasResponseDTO();
        response.setAlbumId(album.getId());
        response.setAlbumNombre(album.getNombre());
        response.setTotalLaminasDistintasRepetidas(items.size());
        response.setTotalCopiasRepetidas(totalCopiasRepetidas);
        response.setRepetidas(items);
        return response;
    }

    private Album buscarAlbumOrThrow(Long albumId) {
        return albumRepository.findById(albumId)
                .orElseThrow(() -> new ResourceNotFoundException("No se encontro el album con ID: " + albumId));
    }

    private Lamina buscarLaminaOrThrow(Long id) {
        return laminaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No se encontro la lamina con ID: " + id));
    }

    private void validarNumeroDentroDeAlbum(Album album, Integer numero) {
        if (numero > album.getTotalLaminasEsperadas()) {
            throw new BusinessValidationException(
                    "El numero de lamina (" + numero + ") supera el total esperado del album ("
                            + album.getTotalLaminasEsperadas() + ").");
        }
    }

    private void aplicarDatos(Lamina lamina, LaminaRequestDTO request) {
        lamina.setNumero(request.getNumero());
        lamina.setNombre(request.getNombre().trim());
        lamina.setTipo(request.getTipo().trim());
        lamina.setCantidad(request.getCantidad());
        if (request.getFotoRuta() != null) {
            lamina.setFotoRuta(request.getFotoRuta());
        }
    }

    private String extraerExtension(String nombreArchivo) {
        int idx = nombreArchivo.lastIndexOf('.');
        if (idx < 0) {
            return "";
        }
        return nombreArchivo.substring(idx).toLowerCase();
    }

    private LaminaResponseDTO mapToResponse(Lamina lamina) {
        LaminaResponseDTO dto = new LaminaResponseDTO();
        dto.setId(lamina.getId());
        dto.setAlbumId(lamina.getAlbum().getId());
        dto.setAlbumNombre(lamina.getAlbum().getNombre());
        dto.setNumero(lamina.getNumero());
        dto.setNombre(lamina.getNombre());
        dto.setTipo(lamina.getTipo());
        dto.setCantidad(lamina.getCantidad());
        int repetidas = Math.max(0, lamina.getCantidad() - 1);
        dto.setCantidadRepetidas(repetidas);
        dto.setEstado(lamina.getCantidad() == 0 ? "FALTANTE" : (repetidas > 0 ? "REPETIDA" : "OBTENIDA"));
        dto.setFotoRuta(lamina.getFotoRuta());
        dto.setFechaCreacion(lamina.getFechaCreacion());
        dto.setFechaModificacion(lamina.getFechaModificacion());
        dto.setCreadoPor(lamina.getCreadoPor());
        dto.setModificadoPor(lamina.getModificadoPor());
        return dto;
    }
}
