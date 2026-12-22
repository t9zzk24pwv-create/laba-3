package exception;

/**
 * Исключение, возникающее при отсутствии зарегистрированной аренды.
 */
public class RentalNotFoundException extends Exception {

    public RentalNotFoundException(String message) {
        super(message);
    }
}
