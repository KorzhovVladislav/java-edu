package pro.korgo.education.java.booking.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pro.korgo.education.java.booking.dto.BookingRequest;
import pro.korgo.education.java.booking.dto.BookingResponse;
import pro.korgo.education.java.booking.service.BookingService;

@RestController
@RequestMapping(BookingController.CONTROLLER_PATH)
public class BookingController {

    static final String CONTROLLER_PATH = "/api/v1/bookings";

    private final BookingService service;

    BookingController(BookingService service) {
        this.service = service;
    }

    @PostMapping
    ResponseEntity<BookingResponse> book(@Valid @RequestBody BookingRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.pay(request));
    }
}
