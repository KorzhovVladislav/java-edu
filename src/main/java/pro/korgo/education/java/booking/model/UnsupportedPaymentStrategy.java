package pro.korgo.education.java.booking.model;

public class UnsupportedPaymentStrategy extends Exception {

    public UnsupportedPaymentStrategy(String message) {
        super(message);
    }

    public UnsupportedPaymentStrategy(String message, Throwable cause) {
        super(message, cause);
    }
}
