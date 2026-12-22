package exception;

/**
 * Исключение при повторной регистрации аренды.
 */
public class DuplicateRentalException extends Exception {

    public DuplicateRentalException(String message) {
        super(message);
    }
}