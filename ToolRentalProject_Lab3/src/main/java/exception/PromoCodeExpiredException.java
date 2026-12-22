package exception;

/**
 * Исключение при использовании просроченного промокода.
 */
public class PromoCodeExpiredException extends Exception {

    public PromoCodeExpiredException(String message) {
        super(message);
    }
}