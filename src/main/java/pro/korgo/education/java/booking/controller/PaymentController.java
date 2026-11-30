package pro.korgo.education.java.booking.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pro.korgo.education.java.booking.model.BookingRequest;
import pro.korgo.education.java.booking.model.BookingResponse;
import pro.korgo.education.java.booking.model.UnsupportedPaymentStrategy;
import pro.korgo.education.java.booking.service.BookingService;

@RestController
@RequestMapping(PaymentController.CONTROLLER_PATH)
public class PaymentController {

    static final String CONTROLLER_PATH = "/api/v1/bookings";

    @Autowired
    private BookingService service;

    @PostMapping
    ResponseEntity<BookingResponse> book(@Valid @RequestBody BookingRequest request) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(service.pay(request));
        } catch (UnsupportedPaymentStrategy ex) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
        }
    }
}
