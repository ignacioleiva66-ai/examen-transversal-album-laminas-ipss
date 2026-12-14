package cl.ipss.albumlaminas.exception;

/**
 * Excepcion lanzada cuando se incumple una regla de negocio o validacion avanzada.
 */
public class BusinessValidationException extends RuntimeException {

    public BusinessValidationException(String message) {
        super(message);
    }
}
