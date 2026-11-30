package pro.korgo.education.java.day_8_10;


public class Task {
    record Foo(String faa){}
    sealed interface Notification/* permits EmailNotification, SmsNotification, PushNotification*/ {}
    record EmailNotification(String email, String subject, String body) implements Notification {}
    record SmsNotification(String phone, String text) implements Notification {}
    record PushNotification(String deviceId, String title, boolean urgent, Foo foo) implements Notification {}

    static String formatNotification(Notification notification) {
        return switch (notification) {
            case EmailNotification(var email, var subject, var body) ->
                    "Email: %s, Subject: %s, Body: %s".formatted(email, subject, body);
            case SmsNotification(var phone, var text) ->
                    "Sms: %s, phone: %s".formatted(text, phone);
            case PushNotification n when n.urgent() ->
                    "[EMERGENCY] Device: %s, theme: %s".formatted(n.deviceId(), n.title());
            case PushNotification(var deviceId, var title, var _, Foo(var faa)) ->
                    "Device: %s, theme: %s, faa: %s".formatted(deviceId, title, faa);
        };
    }

    static void main() {
        System.out.println(formatNotification(new EmailNotification("asd", "asaa", "aaaxzx")));
        System.out.println(formatNotification(new SmsNotification("12312", "asaa")));
        System.out.println(formatNotification(new PushNotification("asd", "asaa", false, new Foo("12312312"))));
        System.out.println(formatNotification(new PushNotification("asd", "asaa", true, new Foo("12312312qw"))));
    }
}
