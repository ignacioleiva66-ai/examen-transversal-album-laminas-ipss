package cl.ipss.albumlaminas.controller;

import cl.ipss.albumlaminas.entity.AuditLog;
import cl.ipss.albumlaminas.service.AuditService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST para consultar la bitacora de auditoria en tiempo real.
 */
@RestController
@RequestMapping("/api/auditoria")
public class AuditController {

    private final AuditService auditService;

    public AuditController(AuditService auditService) {
        this.auditService = auditService;
    }

    @GetMapping
    public ResponseEntity<List<AuditLog>> listarTodo() {
        return ResponseEntity.ok(auditService.listarTodos());
    }

    @GetMapping("/{entidad}")
    public ResponseEntity<List<AuditLog>> listarPorEntidad(@PathVariable String entidad) {
        return ResponseEntity.ok(auditService.listarPorEntidad(entidad));
    }
}
