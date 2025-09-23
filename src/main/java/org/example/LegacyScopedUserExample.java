package org.example;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class LegacyScopedUserExample {
    private static final ThreadLocal<String> USER =
            ThreadLocal.withInitial(() -> "default");

    public static void main(String[] args) {
        try (ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor()) {

            executor.submit(() -> {
                USER.set("Alice");
                System.out.println("Thread: " + Thread.currentThread());
                System.out.println("User: " + USER.get());
            });

            executor.submit(() -> {
                USER.set("Bob");
                System.out.println("Thread: " + Thread.currentThread());
                System.out.println("User: " + USER.get());
            });

            Thread.sleep(200);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println("Main thread "+Thread.currentThread()+" - User: "+USER.get());
    }
}
