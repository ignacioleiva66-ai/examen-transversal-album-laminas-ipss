package cl.ipss.albumlaminas.exception;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.multipart.MaxUploadSizeExceededException;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Manejador global de excepciones para entregar respuestas de error claras
 * y estandarizadas en formato JSON (HTTP 400, 404, 409, 413 y 500).
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Maneja recursos inexistentes devolviendo HTTP 404 Not Found.
     */
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<Map<String, Object>> handleResourceNotFound(ResourceNotFoundException ex) {
        return buildResponse(HttpStatus.NOT_FOUND, "Recurso no encontrado", ex.getMessage(), null);
    }

    /**
     * Maneja duplicados, conflictos de integridad o concurrencia optimista devolviendo HTTP 409 Conflict.
     */
    @ExceptionHandler({
            DuplicateResourceException.class,
            DataIntegrityViolationException.class,
            ObjectOptimisticLockingFailureException.class
    })
    public ResponseEntity<Map<String, Object>> handleConflict(Exception ex) {
        return buildResponse(HttpStatus.CONFLICT, "Conflicto de integridad o recurso duplicado", ex.getMessage(), null);
    }

    /**
     * Maneja JSON malformado o tipos de datos incompatibles devolviendo HTTP 400 Bad Request.
     */
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Map<String, Object>> handleUnreadableMessage(HttpMessageNotReadableException ex) {
        return buildResponse(HttpStatus.BAD_REQUEST, "Cuerpo JSON invalido", ex.getMostSpecificCause().getMessage(), null);
    }

    /**
     * Maneja errores de reglas de negocio devolviendo HTTP 400 Bad Request.
     */
    @ExceptionHandler(BusinessValidationException.class)
    public ResponseEntity<Map<String, Object>> handleBusinessValidation(BusinessValidationException ex) {
        return buildResponse(HttpStatus.BAD_REQUEST, "Error de validacion de negocio", ex.getMessage(), null);
    }

    /**
     * Maneja errores de Jakarta Bean Validation devolviendo el detalle por campo (HTTP 400).
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleValidationErrors(MethodArgumentNotValidException ex) {
        Map<String, String> fieldErrors = new LinkedHashMap<>();
        for (FieldError error : ex.getBindingResult().getFieldErrors()) {
            fieldErrors.put(error.getField(), error.getDefaultMessage());
        }
        return buildResponse(
                HttpStatus.BAD_REQUEST,
                "Datos de entrada invalidos",
                "Revise los campos enviados en la solicitud.",
                fieldErrors
        );
    }

    /**
     * Maneja archivos que superan el limite permitido de carga (HTTP 413).
     */
    @ExceptionHandler(MaxUploadSizeExceededException.class)
    public ResponseEntity<Map<String, Object>> handleMaxSizeException(MaxUploadSizeExceededException ex) {
        return buildResponse(
                HttpStatus.PAYLOAD_TOO_LARGE,
                "Archivo demasiado grande",
                "La foto de la lamina no puede superar los 5 MB.",
                null
        );
    }

    /**
     * Maneja cualquier otra excepcion no controlada devolviendo HTTP 500.
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> handleGenericException(Exception ex) {
        return buildResponse(
                HttpStatus.INTERNAL_SERVER_ERROR,
                "Error interno del servidor",
                ex.getMessage(),
                null
        );
    }

    private ResponseEntity<Map<String, Object>> buildResponse(
            HttpStatus status,
            String error,
            String mensaje,
            Map<String, String> detalles) {

        Map<String, Object> body = new LinkedHashMap<>();
        body.put("timestamp", LocalDateTime.now());
        body.put("status", status.value());
        body.put("error", error);
        body.put("mensaje", mensaje);
        if (detalles != null && !detalles.isEmpty()) {
            body.put("detalles", detalles);
        }
        return new ResponseEntity<>(body, status);
    }
}
