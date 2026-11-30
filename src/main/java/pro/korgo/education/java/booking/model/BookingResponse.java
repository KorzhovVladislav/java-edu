package pro.korgo.education.java.booking.model;

import java.time.Instant;
import java.util.UUID;

public record BookingResponse(
        UUID bookingId,
        PaymentStatus status,
        String paymentDetails,
        Instant createdAt
) {
}
