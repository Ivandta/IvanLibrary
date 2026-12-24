package IvanLibrary.exceptions;

/**
 * Thrown when a requested element or vertex cannot be located in a structure.
 */
public class ElementNotFoundException extends RuntimeException {

    public ElementNotFoundException(String message) {
        super(message);
    }
}
