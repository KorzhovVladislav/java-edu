package pro.korgo.education.java.booking.payment.strategy;

import org.springframework.stereotype.Component;
import pro.korgo.education.java.booking.payment.model.PaymentType;

import java.math.BigDecimal;

@Component
class CardPaymentStrategy extends AbstractPaymentStrategy {

    protected CardPaymentStrategy() {
        super(PaymentType.CARD);
    }

    @Override
    protected String getMessage(BigDecimal amount) {
        return "Payed by bank card %f".formatted(amount);
    }
}
