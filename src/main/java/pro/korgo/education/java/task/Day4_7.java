package pro.korgo.education.java.task;

import pro.korgo.education.java.model.Order;
import pro.korgo.education.java.model.OrderStatus;

import java.util.List;
import java.util.Map;
import java.util.Objects;

import static java.util.stream.Collectors.groupingBy;
import static java.util.stream.Collectors.summingDouble;

public class Day4_7 {

    void main() {
        List<Order> orders = List.of(
                new Order("1", "1", OrderStatus.PAID, 10.0),
                new Order("2", "2", OrderStatus.PAID, 20.0),
                new Order("3", "3", OrderStatus.PAID, 30.0),
                new Order("1", "1", OrderStatus.PAID, 40.0),
                new Order("5", "5", OrderStatus.NEW, 40.0),
                new Order("5", "5", OrderStatus.PAID, 40.0)
        );

        Map<String, Double> grouped = this.groupAndAggregate(orders);
        System.out.println(grouped);

        Double amount = this.safeSearch(orders, "1");
        System.out.println(amount);
        amount = this.safeSearch(orders, "2");
        System.out.println(amount);
        try {
            amount = this.safeSearch(orders, "7");
            System.out.println(amount);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

    }

    public Map<String, Double> groupAndAggregate(List<Order> orders) {
        return orders.stream()
                .filter(Day4_7::isOrderPaid)
                .collect(groupingBy(Order::customerEmail, summingDouble(Order::amount)));
    }

    public Double safeSearch(List<Order> orders, String orderId) {
        return orders.stream()
                .filter(order -> Objects.nonNull(order) && Objects.equals(order.id(), orderId))
                .findFirst()
                .filter(Day4_7::isOrderPaid)
                .map(Order::amount)
                .orElseThrow(() -> new IllegalArgumentException("Order not found or not paid"));
    }

    private static boolean isOrderPaid(Order order) {
        if (Objects.isNull(order)) {
            return false;
        }
        return OrderStatus.PAID.equals(order.status());
    }
}
