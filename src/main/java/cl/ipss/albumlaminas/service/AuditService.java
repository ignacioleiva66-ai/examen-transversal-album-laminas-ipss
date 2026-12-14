package cl.ipss.albumlaminas.service;

import cl.ipss.albumlaminas.entity.AuditLog;
import cl.ipss.albumlaminas.repository.AuditLogRepository;
import org.springframework.data.domain.AuditorAware;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Servicio encargado de registrar y consultar eventos de auditoria en tiempo real.
 */
@Service
public class AuditService {

    private final AuditLogRepository auditLogRepository;
    private final AuditorAware<String> auditorAware;

    public AuditService(AuditLogRepository auditLogRepository, AuditorAware<String> auditorAware) {
        this.auditLogRepository = auditLogRepository;
        this.auditorAware = auditorAware;
    }

    /**
     * Guarda un evento de auditoria asociado a una entidad y accion.
     */
    public void registrar(String entidad, Long entidadId, String accion, String detalle) {
        String usuario = auditorAware.getCurrentAuditor().orElse("sistema-ipss");
        AuditLog log = new AuditLog(entidad, entidadId, accion, detalle, usuario);
        auditLogRepository.save(log);
    }

    /**
     * Lista todos los eventos de auditoria ordenados del mas reciente al mas antiguo.
     */
    public List<AuditLog> listarTodos() {
        return auditLogRepository.findAllByOrderByFechaHoraDesc();
    }

    /**
     * Filtra los eventos de auditoria por tipo de entidad (ej. ALBUM, LAMINA).
     */
    public List<AuditLog> listarPorEntidad(String entidad) {
        return auditLogRepository.findByEntidadIgnoreCaseOrderByFechaHoraDesc(entidad);
    }
}
