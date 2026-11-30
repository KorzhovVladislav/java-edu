package pro.korgo.education.java.booking.service;

import org.springframework.stereotype.Service;
import pro.korgo.education.java.booking.model.*;
import pro.korgo.education.java.booking.strategy.payment.PaymentStrategy;

import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class BookingService {

    private final Map<PaymentType, PaymentStrategy> strategies;

    BookingService(List<PaymentStrategy> paymentStrategyList) {
        strategies = paymentStrategyList.stream().collect(Collectors.toMap(PaymentStrategy::getSupportedType, Function.identity()));
    }

    public BookingResponse pay(BookingRequest bookingRequest) throws UnsupportedPaymentStrategy {
        if (!strategies.containsKey(bookingRequest.paymentType())) {
            throw new UnsupportedPaymentStrategy("payment strategy not found");
        }

        PaymentResult paymentResult = strategies.get(bookingRequest.paymentType()).pay(bookingRequest.amount());
        return new BookingResponse(
                UUID.randomUUID(),
                paymentResult.status(),
                paymentResult.message(),
                Instant.now()
        );
    }

}
