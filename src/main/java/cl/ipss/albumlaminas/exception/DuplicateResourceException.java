package cl.ipss.albumlaminas.exception;

/**
 * Excepcion lanzada cuando se intenta registrar un recurso duplicado
 * o que genera conflicto de integridad (HTTP 409 Conflict).
 */
public class DuplicateResourceException extends RuntimeException {

    public DuplicateResourceException(String message) {
        super(message);
    }
}
