package library.model;

/**
 * Implemented by items that may leave the library on a loan.
 */
public interface Borrowable {
    boolean isAvailable();

    void markBorrowed();

    void markReturned();
}
