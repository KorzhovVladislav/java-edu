package pro.korgo.education.java.booking.exception;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @Value("${app.production}")
    private boolean production;

    @ExceptionHandler(UnsupportedPaymentStrategyException.class)
    ProblemDetail handleUnsupportedPaymentStrategyException(UnsupportedPaymentStrategyException ex) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, ex.getMessage());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    ProblemDetail handleMethodArgumentNotValidException(MethodArgumentNotValidException ex) {
        var result = ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, "Validation failed");
        Map<String, String> errors = ex.getBindingResult().getFieldErrors()
                .stream()
                .collect(
                        Collectors.groupingBy(
                                FieldError::getField,
                                Collectors.mapping(
                                        fe -> Objects.requireNonNullElse(fe.getDefaultMessage(), "Invalid value"),
                                        Collectors.joining(", ")
                                )
                        )
                );
        result.setProperty("errors", errors);
        return result;
    }

    @ExceptionHandler(Exception.class)
    ProblemDetail handleUnhandled(Exception ex) {
        return ProblemDetail.forStatusAndDetail(
                HttpStatus.INTERNAL_SERVER_ERROR,
                production ? "Internal server error" : ex.getMessage()
        );
    }
}
