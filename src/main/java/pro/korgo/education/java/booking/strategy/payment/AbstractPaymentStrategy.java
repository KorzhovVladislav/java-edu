package pro.korgo.education.java.booking.strategy.payment;

import pro.korgo.education.java.booking.model.PaymentResult;
import pro.korgo.education.java.booking.model.PaymentStatus;
import pro.korgo.education.java.booking.model.PaymentType;

import java.math.BigDecimal;

import static java.util.Objects.isNull;

public abstract class AbstractPaymentStrategy implements PaymentStrategy {
    PaymentType supportedType;

    protected AbstractPaymentStrategy(PaymentType supportedType) {
        this.supportedType = supportedType;
    }

    @Override
    public PaymentType getSupportedType() {
        return supportedType;
    }

    @Override
    public PaymentResult pay(BigDecimal amount) {
        if (isNull(amount) || BigDecimal.ZERO.compareTo(amount) >= 0) {
            return new PaymentResult(PaymentStatus.FAILED, "amount should be positive and not null!");
        }
        return new PaymentResult(PaymentStatus.SUCCESS, supportedType.getResultString(amount));
    }
}
