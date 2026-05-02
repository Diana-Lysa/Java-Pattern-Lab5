public class Main {
    public static void main(String[] args) {
        System.out.println("Лабораторна робота №5: Патерни (Функціональний підхід)\n");

        System.out.println("1. Strategy (Логістична система)");
        double cargoWeight = 25.5;

        double airCost = Strategy.DeliveryCalculator.calculate(cargoWeight, Strategy.DeliveryMethods::airStrategy);
        System.out.printf("Авіадоставка (з ПДВ): %.2f грн%n", airCost);

        double truckCost = Strategy.DeliveryCalculator.calculate(cargoWeight, Strategy.DeliveryMethods::truckStrategy);
        System.out.printf("Доставка фурою (з ПДВ): %.2f грн%n", truckCost);

        double promoCost = Strategy.DeliveryCalculator.calculate(cargoWeight, w -> w * 2);
        System.out.printf("Акційна доставка: %.2f грн%n\n", promoCost);

        System.out.println(" 2. Factory Method (Система сповіщень)");

        Factory_method.Notification push = Factory_method.NotificationFactory.create("PUSH");
        push.send("Ваш пароль змінено!");

        Factory_method.Notification tg = Factory_method.NotificationFactory.create("TELEGRAM");
        tg.send("Нове повідомлення у чаті.");

        Factory_method.NotificationFactory.registerType("SLACK", () -> msg -> System.out.println("[Slack API] Work chat: " + msg));

        Factory_method.Notification slack = Factory_method.NotificationFactory.create("SLACK");
        slack.send("Команда, пора на мітинг!");

        System.out.println();

        System.out.println(" 3. Decorator (Конвеєр обробки повідомлення)");

        Decorator.MessageProcessor secureProcessor = new Decorator.MessageProcessor(
                Decorator.Filters::trim,
                Decorator.Filters::censor,
                Decorator.Filters::maskSensitiveData,
                s -> s.toUpperCase() // Лямбда на льоту
        );

        String rawMessage = "   Увага! Мій номер карти 4444555566667777. Це не реклама!   ";
        System.out.println("Оригінал: " + rawMessage);
        System.out.println("Після обробки: " + secureProcessor.process(rawMessage));

        Decorator.MessageProcessor webProcessor = new Decorator.MessageProcessor(
                Decorator.Filters::trim,
                Decorator.Filters::addSignature,
                Decorator.Filters::wrapInHtml
        );

        System.out.println("\nДля веб-сторінки:");
        System.out.println(webProcessor.process("Привіт, Діано! Робота над патернами завершена."));

        System.out.println();
        System.out.println(" 4. Execute Around (Управління виконанням)");

        Execute_around.withLogging("Завантаження даних", () -> {
            try { Thread.sleep(150); } catch (InterruptedException e) {}
            System.out.println("Дані успішно зчитано з диска.");
        });

        String result = Execute_around.computeWithTimer("Генерація звіту", () -> {
            return "Звіт за квітень 2026";
        });
        System.out.println("Отримано результат: " + result);

        Execute_around.DatabaseSession.execute(session -> {
            session.query("SELECT * FROM users");
            session.query("UPDATE settings SET theme='dark'");
        });
    }
}