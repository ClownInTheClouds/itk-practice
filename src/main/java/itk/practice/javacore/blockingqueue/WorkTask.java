package itk.practice.javacore.blockingqueue;

public final class WorkTask implements Runnable {

    private static final long SLEEP_TIME = 100L;

    private final String taskMessage;

    public WorkTask(String taskMessage) {
        this.taskMessage = taskMessage;
    }

    @Override
    public void run() {
        System.out.println(Thread.currentThread().getName() + " is executing " + this);
        sleep();
    }

    @Override
    public String toString() {
        return taskMessage;
    }

    private static void sleep() {
        try {
            Thread.sleep(SLEEP_TIME);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}