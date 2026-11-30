package pro.korgo.education.java.booking.dto;

import pro.korgo.education.java.booking.payment.model.PaymentStatus;

import java.time.Instant;
import java.util.UUID;

public record BookingResponse(
        UUID bookingId,
        PaymentStatus status,
        String paymentDetails,
        Instant createdAt
) {
}
