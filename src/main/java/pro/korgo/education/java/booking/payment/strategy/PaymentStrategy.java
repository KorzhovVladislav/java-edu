package pro.korgo.education.java.booking.payment.strategy;

import pro.korgo.education.java.booking.payment.model.PaymentResult;
import pro.korgo.education.java.booking.payment.model.PaymentType;

import java.math.BigDecimal;

public interface PaymentStrategy {

    PaymentType getSupportedType();
    PaymentResult pay(BigDecimal amount);
}
