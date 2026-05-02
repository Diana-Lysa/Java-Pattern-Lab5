import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public class Factory_method {

    public interface Notification {
        void send(String msg);
    }

    public static class SMS implements Notification {
        public void send(String msg) { System.out.println("[Мережа оператора] Відправка SMS: " + msg); }
    }

    public static class Email implements Notification {
        public void send(String msg) { System.out.println("[SMTP Server] Відправка Email на пошту: " + msg); }
    }

    public static class Push implements Notification {
        public void send(String msg) { System.out.println("[Firebase] Надсилання Push-сповіщення: " + msg); }
    }

    public static class Telegram implements Notification {
        public void send(String msg) { System.out.println("[Telegram Bot API] Повідомлення в месенджер: " + msg); }
    }

    public static class NotificationFactory {
        private static final Map<String, Supplier<Notification>> REGISTRY = new HashMap<>();

        static {
            REGISTRY.put("SMS", SMS::new);
            REGISTRY.put("EMAIL", Email::new);
            REGISTRY.put("PUSH", Push::new);
            REGISTRY.put("TELEGRAM", Telegram::new);
        }

        public static Notification create(String type) {
            System.out.println("[Factory] Отримано запит на створення сервісу: " + type);

            Supplier<Notification> supplier = REGISTRY.get(type.toUpperCase());

            if (supplier == null) {
                System.err.println("[Factory] Тип " + type + " не підтримується. Повернення порожнього сервісу.");
                return msg -> System.out.println("[Void] Повідомлення проігноровано: " + msg);
            }

            return supplier.get();
        }

        public static void registerType(String name, Supplier<Notification> supplier) {
            REGISTRY.put(name.toUpperCase(), supplier);
            System.out.println("[Factory] Новий тип " + name + " успішно зареєстровано.");
        }
    }
}