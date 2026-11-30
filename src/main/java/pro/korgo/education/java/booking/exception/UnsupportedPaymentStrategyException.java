package pro.korgo.education.java.booking.exception;

public class UnsupportedPaymentStrategyException extends RuntimeException {

    public UnsupportedPaymentStrategyException(String message) {
        super(message);
    }

    public UnsupportedPaymentStrategyException(String message, Throwable cause) {
        super(message, cause);
    }
}
