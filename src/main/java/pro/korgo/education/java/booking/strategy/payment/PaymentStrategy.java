package pro.korgo.education.java.booking.strategy.payment;

import pro.korgo.education.java.booking.model.PaymentResult;
import pro.korgo.education.java.booking.model.PaymentType;
import pro.korgo.education.java.booking.model.UnsupportedPaymentStrategy;

import java.math.BigDecimal;

public interface PaymentStrategy {

    PaymentType getSupportedType();
    PaymentResult pay(BigDecimal amount) throws UnsupportedPaymentStrategy;
}
