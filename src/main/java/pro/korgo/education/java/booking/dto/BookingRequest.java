package pro.korgo.education.java.booking.dto;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import pro.korgo.education.java.booking.payment.model.PaymentType;

import java.math.BigDecimal;
import java.time.Instant;

public record BookingRequest(
        @NotBlank String userId,
        @NotBlank String roomId,
        @NotNull @Future Instant startTime,
        @Positive int durationMinutes,
        @NotNull @Positive BigDecimal amount,
        @NotNull PaymentType paymentType
) {}
