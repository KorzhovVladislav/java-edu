package pro.korgo.education.java.day_11_14;

import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.Optional;

public class TimePractice {

    private static final DateTimeFormatter FORMATTER  = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");

    void foo(String isoDateString, long flightDurationMinutes) {
        System.out.println(isoDateString);
         Optional<ZonedDateTime> convertedDateTime = Optional.ofNullable(isoDateString)
                .map(ZonedDateTime::parse)
                .map(zonedDateTime -> zonedDateTime.withZoneSameInstant(ZoneId.of("+04:00")))
                .map(zonedDateTime -> zonedDateTime.plusMinutes(flightDurationMinutes));

        String parsed = convertedDateTime
                .map(zonedDateTime -> zonedDateTime.format(TimePractice.FORMATTER))
                .orElse("");

        System.out.println(parsed);

        convertedDateTime.ifPresent(
                zonedDateTime -> System.out.println(Duration.between(Instant.now(), zonedDateTime)
                        .toMinutes())
        );
    }

    static void main() {
        new TimePractice().foo(
                DateTimeFormatter.ISO_DATE_TIME.format(Instant.now().atZone(ZoneId.of("+03:00"))),
                60
        );
    }
}
