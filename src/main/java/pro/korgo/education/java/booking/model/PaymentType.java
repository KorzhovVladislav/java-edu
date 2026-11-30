package pro.korgo.education.java.booking.model;

import java.math.BigDecimal;

import static java.util.Objects.isNull;

public enum PaymentType {

    BONUS_POINTS("Payed by bonus card"),
    CARD("Payed by bank card"),
    CARD1("Payed by bank card"),
    CORPORATE("Payed by corporate");

    public final String resultString;

    PaymentType(
            String result
    ) {
        this.resultString = result;
    }

    public String getResultString(BigDecimal amount) {
        if (isNull(amount)) {
            throw new IllegalArgumentException("amount should be not null");
        }
        return this.resultString.concat(" %f".formatted(amount));
    }
}
