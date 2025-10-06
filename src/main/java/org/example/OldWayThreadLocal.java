package org.example;

import java.time.Instant;
import java.time.Duration;
import java.util.*;
import java.util.concurrent.*;

public class OldWayThreadLocal {

    // ❌ ThreadLocal : risque de fuite mémoire dans les pools
    private static final ThreadLocal<String> userId = new ThreadLocal<>();
    private static final ThreadLocal<String> requestId = new ThreadLocal<>();
    private static final ThreadLocal<String> traceId = new ThreadLocal<>();
    private static final ThreadLocal<Instant> startTime = new ThreadLocal<>();

    /**
     * Approche avec ThreadLocal et Platform Threads (pool limité)
     * PROBLÈMES :
     * - Pool de threads réutilisés = risque de fuite mémoire
     * - Obligation de faire remove() dans finally
     * - Ne scale pas avec des milliers de threads
     * - Mutable : peut être modifié par erreur
     */
    public void processRequests(List<Request> requests) throws InterruptedException {
        // Pool limité de platform threads (lourds)
        ExecutorService executor = Executors.newFixedThreadPool(100);

        for (Request request : requests) {
            executor.submit(() -> {
                // ⚠️ Doit SET les valeurs pour chaque thread du pool
                userId.set(request.userId());
                requestId.set(request.requestId());
                traceId.set(request.traceId());
                startTime.set(Instant.now());

                try {
                    processRequest(request);
                } finally {
                    // ⚠️ CRITIQUE : Ne pas oublier de nettoyer !
                    // Si oublié = fuite mémoire
                    userId.remove();
                    requestId.remove();
                    traceId.remove();
                    startTime.remove();
                }
            });
        }

        executor.shutdown();
        executor.awaitTermination(5, TimeUnit.MINUTES);
    }

    private void processRequest(Request request) {
        // Récupération depuis ThreadLocal
        String user = userId.get();
        String reqId = requestId.get();

        log("Début traitement");

        // Appels à d'autres méthodes
        validateRequest();
        saveToDatabase();

        log("Fin traitement");
    }

    private void validateRequest() {
        // ThreadLocal accessible partout dans le thread
        String user = userId.get();
        log("Validation pour user: " + user);
    }

    private void saveToDatabase() {
        String reqId = requestId.get();
        log("Sauvegarde request: " + reqId);
    }

    private void log(String message) {
        String user = userId.get();
        String reqId = requestId.get();
        Instant start = startTime.get();

        long elapsed = start != null ?
                Duration.between(start, Instant.now()).toMillis() : 0;

        System.out.printf("[Thread-%d][%s][%s][%dms] %s%n",
                Thread.currentThread().threadId(), user, reqId, elapsed, message);
    }

    record Request(String userId, String requestId, String traceId, String data) {}

    public static void main(String[] args) throws InterruptedException {
        OldWayThreadLocal service = new OldWayThreadLocal();

        // Générer 1000 requêtes
        List<Request> requests = new ArrayList<>();
        for (int i = 0; i < 1000; i++) {
            requests.add(new Request(
                    "user" + (i % 10),
                    "REQ-" + i,
                    "TRACE-" + i,
                    "data-" + i
            ));
        }

        long start = System.currentTimeMillis();
        service.processRequests(requests);
        long duration = System.currentTimeMillis() - start;

        System.out.println("\n❌ APPROCHE THREADLOCAL");
        System.out.println("Durée: " + duration + " ms");
        System.out.println("Problèmes:");
        System.out.println("- Pool limité à 100 threads = lent");
        System.out.println("- Risque d'oubli de remove()");
        System.out.println("- Fuite mémoire potentielle");
        System.out.println("- Ne scale pas au-delà de quelques centaines de threads");
    }
}