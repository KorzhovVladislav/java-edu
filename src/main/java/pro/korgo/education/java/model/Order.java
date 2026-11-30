package pro.korgo.education.java.model;

public record Order(String id, String customerEmail, OrderStatus status, double amount) {
}
