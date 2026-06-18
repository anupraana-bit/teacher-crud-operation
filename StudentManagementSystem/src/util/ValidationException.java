package util;

/**
 * Thrown by the Controller layer whenever user-supplied data fails
 * a business validation rule (bad email format, marks out of range,
 * duplicate student id, etc.)
 */
public class ValidationException extends Exception {

    public ValidationException(String message) {
        super(message);
    }
}
