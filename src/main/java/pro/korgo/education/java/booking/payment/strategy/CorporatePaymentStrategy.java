package pro.korgo.education.java.booking.payment.strategy;

import org.springframework.stereotype.Component;
import pro.korgo.education.java.booking.payment.model.PaymentType;

import java.math.BigDecimal;

@Component
class CorporatePaymentStrategy extends AbstractPaymentStrategy {

    protected CorporatePaymentStrategy() {
        super(PaymentType.CORPORATE);
    }

    @Override
    protected String getMessage(BigDecimal amount) {
        return "Payed by corporate account %f".formatted(amount);
    }
}
