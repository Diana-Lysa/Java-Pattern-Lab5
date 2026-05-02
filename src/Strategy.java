import java.util.function.ToDoubleFunction;

public class Strategy {

    public static class DeliveryCalculator {

        public static double calculate(double weight, ToDoubleFunction<Double> strategy) {
            System.out.println("Аналіз вантажу вагою: " + weight + " кг...");
            double finalPrice = strategy.applyAsDouble(weight);

            return finalPrice * 1.20;
        }
    }

    public static class DeliveryMethods {

        public static double airStrategy(double weight) {
            return 500 + (weight * 50);
        }

        public static double seaStrategy(double weight) {
            return 100 + (weight * 5);
        }

        public static double truckStrategy(double weight) {
            return 200 + (weight * 15);
        }
    }
}