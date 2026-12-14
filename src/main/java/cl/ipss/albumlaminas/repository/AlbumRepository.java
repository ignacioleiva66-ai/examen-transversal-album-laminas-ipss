package cl.ipss.albumlaminas.repository;

import cl.ipss.albumlaminas.entity.Album;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositorio JPA para operaciones de acceso a datos de la entidad Album.
 */
@Repository
public interface AlbumRepository extends JpaRepository<Album, Long> {

    boolean existsByNombreIgnoreCase(String nombre);
}
