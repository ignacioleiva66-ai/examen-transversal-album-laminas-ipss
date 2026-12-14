package cl.ipss.albumlaminas.repository;

import cl.ipss.albumlaminas.entity.Lamina;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio JPA para operaciones de acceso a datos de la entidad Lamina.
 */
@Repository
public interface LaminaRepository extends JpaRepository<Lamina, Long> {

    List<Lamina> findByAlbumIdOrderByNumeroAsc(Long albumId);

    Optional<Lamina> findByAlbumIdAndNumero(Long albumId, Integer numero);

    List<Lamina> findByAlbumIdAndCantidadGreaterThanOrderByNumeroAsc(Long albumId, Integer cantidad);
}
