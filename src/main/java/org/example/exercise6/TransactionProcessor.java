package org.example.exercise6;

import java.time.Duration;
import java.time.Instant;
import java.util.List;

public class TransactionProcessor {

     static void main(String[] args) {
        var transactions = List.of("TX-001", "TX-002", "TX-003");

        for (var transaction : transactions) {  // We don’t actually use the transaction ID
            Instant start = Instant.now();

            processTransaction();  // simulate some business logic

            Instant end = Instant.now();
            Duration duration = Duration.between(start, end);
            System.out.println("Processed transaction in " + duration.toMillis() + " ms");
        }
    }

    private static void processTransaction() {
        try {
            Thread.sleep(500); // simulate some I/O or computation

        } catch (/* TODO replace with unnamed variable*/ InterruptedException interruptedException) {
            // Unnamed catch parameter: we acknowledge but ignore the exception
            Thread.currentThread().interrupt();
        }
    }
}