package cl.ipss.albumlaminas.repository;

import cl.ipss.albumlaminas.entity.AuditLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repositorio JPA para consultar la bitacora de auditoria en tiempo real.
 */
@Repository
public interface AuditLogRepository extends JpaRepository<AuditLog, Long> {

    List<AuditLog> findAllByOrderByFechaHoraDesc();

    List<AuditLog> findByEntidadIgnoreCaseOrderByFechaHoraDesc(String entidad);
}
