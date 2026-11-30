package pro.korgo.education.java.booking.strategy.payment;

import org.springframework.stereotype.Component;
import pro.korgo.education.java.booking.model.PaymentType;

@Component
public class BonusPaymentStrategy  extends AbstractPaymentStrategy {

    protected BonusPaymentStrategy() {
        super(PaymentType.BONUS_POINTS);
    }
}
