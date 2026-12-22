package exception;

/**
 * Исключение при некорректном промокоде.
 */
public class InvalidPromoCodeException extends RuntimeException {

    public InvalidPromoCodeException(String message) {
        super(message);
    }
}