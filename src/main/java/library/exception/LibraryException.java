package library.exception;

/**
 * Base type for every rule violation in the library domain.
 */
public class LibraryException extends Exception {
    public LibraryException(String message) {
        super(message);
    }
}
