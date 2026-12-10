package itk.practice.javacore.complitablefuture;

import java.util.concurrent.ThreadLocalRandom;

public final class ServiceSimulator {

    private static final long MIN_DELAY_MS = 1000;
    private static final long MAX_DELAY_MS = 3000;
    private static final double FAILURE_RATE = 0.2;

    private ServiceSimulator() {
    }

    public static void simulateDelay() {
        try {
            Thread.sleep(ThreadLocalRandom.current().nextLong(MIN_DELAY_MS, MAX_DELAY_MS + 1));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Task interrupted", e);
        }
    }

    public static boolean shouldFail() {
        return ThreadLocalRandom.current().nextDouble() < FAILURE_RATE;
    }
}