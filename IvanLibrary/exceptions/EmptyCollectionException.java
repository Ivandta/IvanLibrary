package IvanLibrary.exceptions;

/**
 * Thrown when an operation attempts to access or remove an element
 * from an empty data structure.
 */
public class EmptyCollectionException extends RuntimeException {

    public EmptyCollectionException(String collectionName) {
        super("The " + collectionName + " is empty.");
    }
}
