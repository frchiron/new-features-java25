package org.example;

import java.time.Instant;
import java.time.Duration;
import java.util.*;
import java.util.concurrent.*;

public class OrderMicroService {

    // TODO: Déclarer les ScopedValues nécessaires
    public static final ScopedValue<String> USER_ID = ScopedValue.newInstance();
    public static final ScopedValue<String> ORDER_ID = null/* TODO */;
    public static final ScopedValue<String> SESSION_ID = null/* TODO */;
    public static final ScopedValue<Instant> START_TIME = null/* TODO */;
    public static final ScopedValue<String> CORRELATION_ID = null/* TODO */;

    /**
     * Traite une liste de commandes avec Virtual Threads
     * Chaque commande doit passer par plusieurs étapes :
     * 1. Validation
     * 2. Vérification du stock
     * 3. Calcul du prix
     * 4. Traitement du paiement
     * 5. Envoi de confirmation
     */
    public List<OrderResult> processOrders(List<Order> orders) {
        System.out.println("📦 Traitement de " + orders.size() + " commandes...\n");

        List<OrderResult> results = new ArrayList<>();

        // TODO: Créer un ExecutorService avec des Virtual Threads
        try (var executor =   Executors.newVirtualThreadPerTaskExecutor() ) {

            List<Future<OrderResult>> futures = new ArrayList<>();

            for (Order order : orders) {
                // TODO: Soumettre une tâche qui crée un scope et traite la commande
                Future<OrderResult> future = executor.submit(() -> {
                    // TODO: Créer un scope avec toutes les valeurs nécessaires
                    return ScopedValue.where(USER_ID, order.userId())
                            .where(null,null/* TODO: ORDER_ID */)
                            .where(null,null/* TODO: SESSION_ID */)
                            .where(null,null/* TODO: START_TIME */)
                            .where(null,null/* TODO: CORRELATION_ID */)
                            .call(() -> {
                                return processOrder(order);
                            });
                });

                futures.add(future);
            }

            // Collecter tous les résultats
            for (Future<OrderResult> future : futures) {
                try {
                    results.add(future.get());
                } catch (Exception e) {
                    System.err.println("Erreur lors du traitement: " + e.getMessage());
                }
            }
        }

        System.out.println("\n✅ Toutes les commandes traitées !");
        return results;
    }

    private OrderResult processOrder(Order order) {
        log("📋 Début du traitement");

        try {
            // TODO: Appeler les différentes étapes
            validateOrder(order);
            checkStock(order);
            double price = calculatePrice(order);
            processPayment(order, price);
            sendConfirmation(order);

            log("✅ Commande traitée avec succès");
            return new OrderResult(ORDER_ID.get(), "SUCCESS", price);

        } catch (Exception e) {
            log("❌ Erreur: " + e.getMessage());
            return new OrderResult(ORDER_ID.get(), "FAILED", 0.0);
        }
    }

    private void validateOrder(Order order) {
        // TODO: Récupérer USER_ID et ORDER_ID depuis le scope
        String userId = null/* TODO */;
        String orderId = null/* TODO */;

        log("🔍 Validation de la commande");
        simulateWork(50);

        if (order.items().isEmpty()) {
            throw new IllegalStateException("Commande vide");
        }
    }

    private void checkStock(Order order) {
        log("📦 Vérification du stock");
        simulateWork(100);

        // TODO: Lancer des sous-tâches pour vérifier chaque article en parallèle
        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {

            for (String item : order.items()) {
                executor.submit(() -> {
                    // TODO: Les ScopedValues sont automatiquement propagés ici
                    // Vérifier que USER_ID, ORDER_ID sont accessibles
                    log("  📊 Vérif stock pour: " + item);
                    simulateWork(30);
                });
            }
        }
    }

    private double calculatePrice(Order order) {
        log("💰 Calcul du prix");
        simulateWork(50);

        // TODO: Calculer le prix total
        double total = order.items().size() * 29.99;

        log(String.format("  Prix total: %.2f€", total));
        return total;
    }

    private void processPayment(Order order, double amount) {
        log(String.format("💳 Traitement du paiement: %.2f€", amount));
        simulateWork(200);

        // TODO: Utiliser CORRELATION_ID pour tracer le paiement
        String correlationId = null/* TODO */;
        log("  ID de corrélation paiement: " + correlationId);
    }

    private void sendConfirmation(Order order) {
        log("📧 Envoi de la confirmation");
        simulateWork(80);

        // TODO: Récupérer SESSION_ID pour personnaliser l'email
        String sessionId =null /* TODO */;
    }

    private void log(String message) {
        // TODO: Afficher un log complet avec toutes les infos du scope
        String userId = null/* TODO: récupérer USER_ID */;
        String orderId = null/* TODO: récupérer ORDER_ID */;
        Instant start = null/* TODO: récupérer START_TIME */;

        long elapsed = -5/* TODO: calculer le temps écoulé en ms */;

        System.out.printf("[VT-%d][User:%s][Order:%s][%dms] %s%n",
                Thread.currentThread().threadId(),
                userId,
                orderId,
                elapsed,
                message
        );
    }

    private void simulateWork(int millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    // Classes de support
    record Order(String userId, List<String> items) {
        public String generateOrderId() {
            return "ORD-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        }

        public String generateSessionId() {
            return "SESS-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        }

        public String generateCorrelationId() {
            return "CORR-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        }
    }

    record OrderResult(String orderId, String status, double amount) {}

    // Tests
    public static void main(String[] args) {
        OrderMicroService service = new OrderMicroService();

        // TODO: Créer plusieurs commandes de test
        List<Order> orders = List.of(
                new Order("alice@example.com", List.of("Laptop", "Mouse", "Keyboard")),
                new Order("bob@example.com", List.of("Phone", "Charger")),
                new Order("charlie@example.com", List.of("Tablet")),
                new Order("diana@example.com", List.of("Monitor", "Cable", "Stand", "Webcam"))
        );

        long start = System.currentTimeMillis();
        List<OrderResult> results = service.processOrders(orders);
        long duration = System.currentTimeMillis() - start;

        System.out.println("\n" + "=".repeat(60));
        System.out.println("📊 RÉSULTATS");
        System.out.println("=".repeat(60));
        System.out.println("Commandes traitées: " + results.size());
        System.out.println("Durée totale: " + duration + " ms");
        System.out.println("Temps moyen/commande: " + (duration / results.size()) + " ms");

        results.forEach(r ->
                System.out.printf("  %s: %s (%.2f€)%n", r.orderId(), r.status(), r.amount())
        );
    }
}