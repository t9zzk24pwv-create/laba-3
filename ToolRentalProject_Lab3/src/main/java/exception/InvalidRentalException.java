package exception;

/**
 * Исключение при некорректных данных аренды.
 */
public class InvalidRentalException extends RuntimeException {

    public InvalidRentalException(String message) {
        super(message);
    }
}