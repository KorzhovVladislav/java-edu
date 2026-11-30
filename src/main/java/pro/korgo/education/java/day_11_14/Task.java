package pro.korgo.education.java.day_11_14;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.Instant;
import java.util.List;
import java.util.concurrent.*;

public class Task {

    private record Item() {
    }

    private record UserProfile(String id, String name) {
    }

    private record Order(String userId, List<Item> items) {
    }

    private record UserDashboard(UserProfile profile, List<Order> orders, BigDecimal balance) {
    }

    private static UserProfile fetchUserProfile(String userId) throws InterruptedException {

        Thread.sleep(500);
        return new UserProfile(userId, "user %s".formatted(userId));
    }

    private static List<Order> fetchUserOrders(String userId) throws InterruptedException {
        Thread.sleep(500);
        return List.of(new Order(userId, List.of()));
    }

    private static BigDecimal fetchUserBalance(String userId) throws InterruptedException {
        Thread.sleep(500);
        return BigDecimal.valueOf(1000);
    }

    private static UserDashboard getDashboard(String userId) {
        try (ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor()) {

            Future<UserProfile> profileFuture = executor.submit(() -> fetchUserProfile(userId));
            Future<List<Order>> ordersFuTure = executor.submit(() -> fetchUserOrders(userId));
            Future<BigDecimal> balanceFuture = executor.submit(() -> fetchUserBalance(userId));
            return new UserDashboard(
                    profileFuture.get(),
                    ordersFuTure.get(),
                    balanceFuture.get()
            );
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt(); // <-- ОБЯЗАТЕЛЬНО!
            throw new RuntimeException("Dashboard aggregation interrupted", e);
        } catch (ExecutionException e) {
            throw new RuntimeException("ExecutionException", e);
        }
    }

    static long timeDiff(Instant startTime) {
        return Duration.between(startTime, Instant.now()).toMillis();
    }

    static void main() {
        var startTime = Instant.now();
        getDashboard("first");
        System.out.println("!!!!!");
        System.out.println(timeDiff(startTime));
        System.out.println("?????");
        startTime = Instant.now();
        try {
            new UserDashboard(Task.fetchUserProfile("f"), Task.fetchUserOrders("f"), Task.fetchUserBalance("f"));
            System.out.println(timeDiff(startTime));
        } catch (InterruptedException e) {
            System.out.println("что-то сломалось");
        }
    }
}
