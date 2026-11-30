package pro.korgo.education.java.booking.payment.strategy;

import org.springframework.stereotype.Component;
import pro.korgo.education.java.booking.payment.model.PaymentType;

import java.math.BigDecimal;

@Component
class BonusPaymentStrategy  extends AbstractPaymentStrategy {

    protected BonusPaymentStrategy() {
        super(PaymentType.BONUS_POINTS);
    }

    @Override
    protected String getMessage(BigDecimal amount) {
        return "Payed by bonus card %f".formatted(amount);
    }
}
