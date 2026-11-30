package pro.korgo.education.java.booking.strategy.payment;

import org.springframework.stereotype.Component;
import pro.korgo.education.java.booking.model.PaymentType;

@Component
public class CardPaymentStrategy extends AbstractPaymentStrategy {

    protected CardPaymentStrategy() {
        super(PaymentType.CARD);
    }
}
