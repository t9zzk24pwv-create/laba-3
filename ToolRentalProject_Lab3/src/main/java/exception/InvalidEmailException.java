package exception;

/**
 * Исключение при некорректном адресе электронной почты.
 */
public class InvalidEmailException extends RuntimeException {

    public InvalidEmailException(String message) {
        super(message);
    }
}