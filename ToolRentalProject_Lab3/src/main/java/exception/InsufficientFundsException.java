package exception;

/**
 * Исключение при недостатке денежных средств.
 */
public class InsufficientFundsException extends Exception {

    public InsufficientFundsException(String message) {
        super(message);
    }
}