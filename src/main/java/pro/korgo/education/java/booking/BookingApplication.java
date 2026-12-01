package pro.korgo.education.java.booking;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.PropertySource;

@SpringBootApplication
@PropertySource("classpath:/application.yaml")
public class BookingApplication {

    static void main(String[] args) {
        SpringApplication.run(BookingApplication.class, args);
    }

}
