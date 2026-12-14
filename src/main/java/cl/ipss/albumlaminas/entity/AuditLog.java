package cl.ipss.albumlaminas.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * Entidad para registrar una bitacora detallada de auditoria en tiempo real
 * sobre todas las operaciones realizadas en el sistema.
 */
@Entity
@Table(name = "audit_logs")
public class AuditLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 50)
    private String entidad;

    @Column(name = "entidad_id")
    private Long entidadId;

    @Column(nullable = false, length = 30)
    private String accion;

    @Column(nullable = false, length = 500)
    private String detalle;

    @Column(nullable = false, length = 80)
    private String usuario;

    @Column(name = "fecha_hora", nullable = false)
    private LocalDateTime fechaHora;

    public AuditLog() {
    }

    public AuditLog(String entidad, Long entidadId, String accion, String detalle, String usuario) {
        this.entidad = entidad;
        this.entidadId = entidadId;
        this.accion = accion;
        this.detalle = detalle;
        this.usuario = usuario;
        this.fechaHora = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public String getEntidad() {
        return entidad;
    }

    public Long getEntidadId() {
        return entidadId;
    }

    public String getAccion() {
        return accion;
    }

    public String getDetalle() {
        return detalle;
    }

    public String getUsuario() {
        return usuario;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }
}
