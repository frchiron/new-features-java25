package org.example;

import java.time.Instant;
import java.time.Duration;
import java.util.*;
import java.util.concurrent.*;

public class NewWayScopedValue {

    // ✅ ScopedValue : immutable, pas de fuite, propagation automatique
    public static final ScopedValue<String> USER_ID = ScopedValue.newInstance();
    public static final ScopedValue<String> REQUEST_ID = ScopedValue.newInstance();
    public static final ScopedValue<String> TRACE_ID = ScopedValue.newInstance();
    public static final ScopedValue<Instant> START_TIME = ScopedValue.newInstance();

    /**
     * Approche avec ScopedValue et Virtual Threads
     * AVANTAGES :
     * - Pas de pool : un virtual thread par tâche (légers)
     * - Pas de remove() : cleanup automatique
     * - Scale à des millions de threads
     * - Immutable : impossible de modifier par erreur
     * - Propagation automatique aux sous-tâches
     */
    public void processRequests(List<Request> requests) {
        // Virtual threads : on peut en créer des millions !
        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {

            for (Request request : requests) {
                executor.submit(() -> {
                    // ✅ Création d'un SCOPE avec toutes les valeurs
                    // Les valeurs sont automatiquement disponibles dans ce scope
                    ScopedValue.where(USER_ID, request.userId())
                            .where(REQUEST_ID, request.requestId())
                            .where(TRACE_ID, request.traceId())
                            .where(START_TIME, Instant.now())
                            .run(() -> {
                                processRequest(request);
                                // ✅ Pas de cleanup nécessaire !
                                // Les valeurs disparaissent automatiquement
                            });
                });
            }

        } // ✅ Les virtual threads se terminent automatiquement

        System.out.println("Tous les threads sont terminés proprement !");
    }

    private void processRequest(Request request) {
        // ✅ Récupération depuis ScopedValue (lecture seule)
        String user = USER_ID.get();
        String reqId = REQUEST_ID.get();

        log("Début traitement");

        // Les valeurs sont propagées automatiquement
        validateRequest();
        saveToDatabase();

        // Même dans des sous-tâches virtuelles !
        launchSubTasks();

        log("Fin traitement");
    }

    private void validateRequest() {
        // ✅ Les valeurs sont toujours accessibles
        String user = USER_ID.get();
        log("Validation pour user: " + user);
    }

    private void saveToDatabase() {
        String reqId = REQUEST_ID.get();
        log("Sauvegarde request: " + reqId);
    }

    /**
     * Démonstration de la propagation automatique
     * Les ScopedValues sont hérités par les sous-tâches
     */
    private void launchSubTasks() {
        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {

            // Lancer 3 sous-tâches en parallèle
            for (int i = 1; i <= 3; i++) {
                final int taskNum = i;
                executor.submit(() -> {
                    // ✅ Les ScopedValues du parent sont automatiquement disponibles !
                    log("Sous-tâche " + taskNum + " - user=" + USER_ID.get());
                });
            }

        } // Attente automatique de la fin des sous-tâches
    }

    private void log(String message) {
        // ✅ Accès simple et sûr
        String user = USER_ID.get();
        String reqId = REQUEST_ID.get();
        Instant start = START_TIME.get();

        long elapsed = Duration.between(start, Instant.now()).toMillis();

        System.out.printf("[VT-%d][%s][%s][%dms] %s%n",
                Thread.currentThread().threadId(), user, reqId, elapsed, message);
    }

    record Request(String userId, String requestId, String traceId, String data) {}

    public static void main(String[] args) {
        NewWayScopedValue service = new NewWayScopedValue();

        // On peut traiter beaucoup plus de requêtes !
        List<Request> requests = new ArrayList<>();
        for (int i = 0; i < 10_000; i++) {
            requests.add(new Request(
                    "user" + (i % 100),
                    "REQ-" + i,
                    "TRACE-" + i,
                    "data-" + i
            ));
        }

        long start = System.currentTimeMillis();
        service.processRequests(requests);
        long duration = System.currentTimeMillis() - start;

        System.out.println("\n✅ APPROCHE SCOPEDVALUE");
        System.out.println("Durée: " + duration + " ms");
        System.out.println("Avantages:");
        System.out.println("- 10 000 virtual threads = rapide !");
        System.out.println("- Pas de cleanup manuel");
        System.out.println("- Pas de risque de fuite");
        System.out.println("- Scale à des millions de threads");
        System.out.println("- Propagation automatique aux sous-tâches");
    }
}