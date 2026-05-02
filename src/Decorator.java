import java.util.function.UnaryOperator;
import java.util.stream.Stream;

public class Decorator {

    public static class MessageProcessor {
        private final UnaryOperator<String> pipeline;

        @SafeVarargs
        public MessageProcessor(UnaryOperator<String>... steps) {
            this.pipeline = Stream.of(steps)
                    .reduce(UnaryOperator.identity(), (acc, next) -> s -> next.apply(acc.apply(s)));
        }

        public String process(String text) {
            return pipeline.apply(text);
        }
    }
    public static class Filters {

        // Очищення тексту від зайвих пробілів на початку та в кінці
        public static String trim(String s) {
            return s.trim();
        }

        // Заміна "поганих" слів на зірочки (цензура)
        public static String censor(String s) {
            return s.replaceAll("(?i)спам|реклама", "***");
        }

        // Маскування номерів карток або телефонів (залишає лише останні 4 цифри)
        public static String maskSensitiveData(String s) {
            return s.replaceAll("\\d(?=\\d{4})", "*");
        }

        // Додавання підпису та позначки часу
        public static String addSignature(String s) {
            return s + "\n[Відправлено: " + java.time.LocalDateTime.now() + "]";
        }

        // Форматування під HTML тег
        public static String wrapInHtml(String s) {
            return "<div>" + s + "</div>";
        }
    }
}