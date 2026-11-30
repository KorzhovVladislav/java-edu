package pro.korgo.education.java.booking.service;

import org.springframework.stereotype.Service;
import pro.korgo.education.java.booking.dto.BookingRequest;
import pro.korgo.education.java.booking.dto.BookingResponse;
import pro.korgo.education.java.booking.exception.UnsupportedPaymentStrategyException;
import pro.korgo.education.java.booking.payment.model.PaymentResult;
import pro.korgo.education.java.booking.payment.model.PaymentType;
import pro.korgo.education.java.booking.payment.strategy.PaymentStrategy;

import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class BookingService {

    private final Map<PaymentType, PaymentStrategy> strategies;

    BookingService(List<PaymentStrategy> paymentStrategyList) {
        strategies = paymentStrategyList.stream().collect(Collectors.toMap(PaymentStrategy::getSupportedType, Function.identity()));
    }

    public BookingResponse pay(BookingRequest bookingRequest) {
        PaymentResult paymentResult = Optional.ofNullable(strategies.get(bookingRequest.paymentType()))
                .map(s -> s.pay(bookingRequest.amount()))
                .orElseThrow(() -> new UnsupportedPaymentStrategyException("Payment strategy not supported: " + bookingRequest.paymentType()));

        return new BookingResponse(
                UUID.randomUUID(),
                paymentResult.status(),
                paymentResult.message(),
                Instant.now()
        );
    }

}
