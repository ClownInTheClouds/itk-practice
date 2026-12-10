package itk.practice.javacore.blockingqueue;

import java.util.ArrayList;
import java.util.List;

public class Main {

    private static final int TASKS_PER_PRODUCER = 5;
    private static final int PRODUCERS_COUNT = 2;
    private static final int CONSUMERS_COUNT = 3;

    private static final int QUEUE_CAPACITY = 3;
    private static final BlockingQueue<WorkTask> TASK_QUEUE = new BlockingQueue<>(QUEUE_CAPACITY);

    public static void main(String[] args) throws InterruptedException {
        List<Thread> producers = new ArrayList<>(PRODUCERS_COUNT);
        List<Thread> consumers = new ArrayList<>(CONSUMERS_COUNT);

        for (int i = 0; i < PRODUCERS_COUNT; i++) {
            producers.add(Thread.ofVirtual().name("producer-" + i).start(Main::createTasks));
        }

        for (int i = 0; i < CONSUMERS_COUNT; i++) {
            consumers.add(Thread.ofVirtual().name("consumer-" + i).start(Main::removeTasks));
        }

        for (Thread producer : producers) {
            producer.join();
        }

        for (Thread consumer : consumers) {
            consumer.interrupt();
            consumer.join();
        }

        System.out.println("Done. Queue size: " + TASK_QUEUE.size());
    }

    private static void createTasks() {
        try {
            String producerName = Thread.currentThread().getName();
            for (int i = 0; i < TASKS_PER_PRODUCER; i++) {
                String taskMessage = producerName + " task-" + i;
                WorkTask task = new WorkTask(taskMessage);
                TASK_QUEUE.enqueue(task);
                System.out.println("enqueued: " + task);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private static void removeTasks() {
        while (true) {
            try {
                WorkTask task = TASK_QUEUE.dequeue();
                System.out.println(task + " dequeued by " + Thread.currentThread().getName());
                task.run();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }
}