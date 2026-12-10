package itk.practice.javacore.complitablefuture;

import java.util.concurrent.ThreadLocalRandom;

public final class MockProductService {

    private MockProductService() {
    }

    public static double randomPrice() {
        return round(ThreadLocalRandom.current().nextDouble(500, 2000), 2);
    }

    public static String randomDescription() {
        return "Description loaded from catalog";
    }

    public static double randomRating() {
        return round(ThreadLocalRandom.current().nextDouble(1, 5), 1);
    }

    private static double round(double value, int decimals) {
        double factor = Math.pow(10, decimals);
        return Math.round(value * factor) / factor;
    }
}