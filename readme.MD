Kata Java 25 : Les Nouveautés


## Disclaimer

> TODO add pre-requisites (check javac version)

## Exercice 1 : Primitive Types in Patterns (Preview)

* Objectif : Utiliser le pattern matching avec les types primitifs

* Avant Java 25
```java
public String categorizeNumber(Object obj) {
if (obj instanceof Integer) {
int value = (Integer) obj;
if (value < 0) return "négatif";
if (value == 0) return "zéro";
return "positif";
} else if (obj instanceof Long) {
long value = (Long) obj;
if (value < 0) return "négatif long";
return "positif long";
}
return "pas un nombre";
}
```

* Avec Java 25
```java
public String categorizeNumber(Object obj) {
return switch (obj) {
case int i when i < 0 -> "négatif";
case int i when i == 0 -> "zéro";
case int i -> "positif";
case long l when l < 0 -> "négatif long";
case long l -> "positif long";
default -> "pas un nombre";
};
}
```

* À faire : Squelette de code

```java
public class NumberCategorizer {

    /**
     * Catégorise un objet numérique selon son type et sa valeur
     * - byte: "très petit" si < 10, "petit" sinon
     * - short: "court positif" ou "court négatif"
     * - int: "entier nul", "entier positif", "entier négatif"
     * - long: "long pair" ou "long impair"
     * - float: "décimal simple positif/négatif"
     * - double: "décimal double précision" + signe
     */
    public String categorizeNumber(Object obj) {
        return switch (obj) {
            // TODO: Compléter avec les patterns pour byte
            case byte b when /* TODO */ -> /* TODO */;
            
            // TODO: Compléter avec les patterns pour short
            
            // TODO: Compléter avec les patterns pour int
            
            // TODO: Compléter avec les patterns pour long (pair/impair)
            
            // TODO: Compléter avec les patterns pour float
            
            // TODO: Compléter avec les patterns pour double
            
            default -> "type non supporté";
        };
    }
    
    /**
     * Calcule une opération mathématique sur deux objets numériques
     * Retourne le résultat sous forme de double
     */
    public double calculate(Object a, Object b, String operation) {
        // TODO: Utiliser le pattern matching pour extraire les valeurs
        // et effectuer l'opération demandée (+, -, *, /)
        return switch (a) {
            // TODO: Implémenter
            default -> 0.0;
        };
    }
    
    // Tests
    public static void main(String[] args) {
        NumberCategorizer cat = new NumberCategorizer();
        
        // TODO: Tester avec différents types
        System.out.println(cat.categorizeNumber((byte) 5));
        System.out.println(cat.categorizeNumber((short) -100));
        System.out.println(cat.categorizeNumber(42));
        System.out.println(cat.categorizeNumber(123456789L));
        System.out.println(cat.categorizeNumber(3.14f));
        System.out.println(cat.categorizeNumber(2.718281828));
        
        // TODO: Tester calculate
        System.out.println(cat.calculate(10, 5, "+"));
    }
}
```

## Exercice 2 : Flexible Constructor Bodies (Preview)

* Objectif : Utiliser les statements avant l'appel à super() ou this()

* Avant Java 25
```java
public class User {
private final String username;
private final String email;

    public User(String username, String email) {
        super();
        if (username == null || username.isBlank()) {
            throw new IllegalArgumentException("Username invalide");
        }
        this.username = username;
        this.email = email;
    }
}
```

* Avec Java 25
```java
public class User {
private final String username;
private final String email;

    public User(String username, String email) {
        // Validation AVANT super()
        if (username == null || username.isBlank()) {
            throw new IllegalArgumentException("Username invalide");
        }
        String normalized = email.toLowerCase().trim();
        
        super();
        this.username = username;
        this.email = normalized;
    }
}
```

* À faire : Squelette de code
```java
public class Rectangle {
private final double width;
private final double height;
private final double area;
private final double perimeter;

    /**
     * Constructeur avec validation et calculs préliminaires
     * AVANT super():
     * - Valider que width et height sont > 0
     * - Calculer l'aire
     * - Calculer le périmètre
     * - Loguer la création (optionnel)
     */
    public Rectangle(double width, double height) {
        // TODO: Validation des dimensions
        if (/* TODO */) {
            throw new IllegalArgumentException("Les dimensions doivent être positives");
        }
        
        // TODO: Calculs préliminaires
        double calculatedArea = /* TODO */;
        double calculatedPerimeter = /* TODO */;
        
        // TODO: Log optionnel
        System.out.println("Création d'un rectangle...");
        
        super(); // Appel explicite après les traitements
        
        this.width = width;
        this.height = height;
        this.area = calculatedArea;
        this.perimeter = calculatedPerimeter;
    }
    
    /**
     * Constructeur pour un carré (délégation avec this())
     * AVANT this():
     * - Valider que side > 0
     * - Calculer le côté normalisé (arrondi à 2 décimales)
     */
    public Rectangle(double side) {
        // TODO: Validation
        
        // TODO: Normalisation
        double normalizedSide = /* TODO: arrondir à 2 décimales */;
        
        this(normalizedSide, normalizedSide);
    }
    
    public double getArea() {
        return area;
    }
    
    public double getPerimeter() {
        return perimeter;
    }
    
    @Override
    public String toString() {
        return "Rectangle[width=%.2f, height=%.2f, area=%.2f, perimeter=%.2f]"
            .formatted(width, height, area, perimeter);
    }
    
    // Tests
    public static void main(String[] args) {
        // TODO: Tester les constructeurs
        Rectangle r1 = new Rectangle(5.0, 3.0);
        System.out.println(r1);
        
        Rectangle r2 = new Rectangle(4.0); // carré
        System.out.println(r2);
        
        // TODO: Tester les cas d'erreur
        try {
            Rectangle r3 = new Rectangle(-5.0, 3.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Erreur attendue: " + e.getMessage());
        }
    }
}
```

## Exercice 3 : Stream Gatherers (Finalisation)

* Objectif : Utiliser les nouveaux gatherers pour des opérations de stream avancées
* Avant Java 25
```java
public List<List<Integer>> fixedWindowManual(List<Integer> numbers, int size) {
List<List<Integer>> windows = new ArrayList<>();
for (int i = 0; i <= numbers.size() - size; i++) {
windows.add(numbers.subList(i, i + size));
}
return windows;
}
```
* Avec Java 25
```java
import java.util.stream.Gatherers;

public List<List<Integer>> fixedWindow(List<Integer> numbers, int size) {
return numbers.stream()
.gather(Gatherers.windowFixed(size))
.toList();
}
```

* À faire : Squelette de code
```java

import java.util.stream.Gatherers;
import java.util.*;

public class TemperatureAnalyzer {

    /**
     * Analyse les températures avec des fenêtres glissantes de 3 jours
     * Retourne la température moyenne de chaque fenêtre
     */
    public List<Double> averageByWindow(List<Double> temperatures, int windowSize) {
        // TODO: Utiliser Gatherers.windowSliding
        // TODO: Calculer la moyenne de chaque fenêtre
        return temperatures.stream()
            .gather(/* TODO */)
            .map(window -> /* TODO: calculer la moyenne */)
            .toList();
    }
    
    /**
     * Détecte les séquences de températures croissantes
     * Retourne une liste de séquences (chaque séquence = liste de températures)
     */
    public List<List<Double>> findIncreasingSequences(List<Double> temperatures) {
        // TODO: Créer un gatherer personnalisé
        // Indice: utiliser Gatherer.ofSequential()
        
        List<List<Double>> sequences = new ArrayList<>();
        List<Double> currentSequence = new ArrayList<>();
        
        // TODO: Implémenter la logique de détection
        // Une nouvelle séquence commence quand la température diminue
        
        return sequences;
    }
    
    /**
     * Groupe les températures par tranches de 5°C
     * Ex: 0-5°C, 5-10°C, 10-15°C, etc.
     * Retourne une map: clé = tranche (ex: "5-10"), valeur = liste des températures
     */
    public Map<String, List<Double>> groupByRange(List<Double> temperatures) {
        // TODO: Utiliser les streams et groupingBy
        // TODO: Créer les clés sous forme "min-max"
        return temperatures.stream()
            .collect(/* TODO */);
    }
    
    /**
     * Trouve les pics de température (température > aux 2 voisines)
     * Utilise windowSliding(3)
     */
    public List<Double> findPeaks(List<Double> temperatures) {
        // TODO: Utiliser windowSliding(3)
        // TODO: Vérifier si l'élément du milieu est un pic
        return temperatures.stream()
            .gather(Gatherers.windowSliding(3))
            .filter(window -> /* TODO: vérifier si c'est un pic */)
            .map(window -> /* TODO: extraire la température du milieu */)
            .toList();
    }
    
    /**
     * Calcule les variations de température entre jours consécutifs
     * Utilise mapMulti ou un gatherer personnalisé
     */
    public List<Double> calculateVariations(List<Double> temperatures) {
        // TODO: Pour chaque paire de jours consécutifs, calculer la différence
        // Indice: windowSliding(2)
        return null; // TODO
    }
    
    // Tests
    public static void main(String[] args) {
        TemperatureAnalyzer analyzer = new TemperatureAnalyzer();
        
        List<Double> temps = List.of(
            15.0, 16.5, 18.0, 17.0, 16.0, 19.0, 22.0, 
            24.0, 23.0, 21.0, 20.0, 22.0, 25.0, 27.0
        );
        
        // TODO: Tester chaque méthode
        System.out.println("Moyennes par fenêtre de 3: " + 
            analyzer.averageByWindow(temps, 3));
        
        System.out.println("Séquences croissantes: " + 
            analyzer.findIncreasingSequences(temps));
        
        System.out.println("Groupement par tranches: " + 
            analyzer.groupByRange(temps));
        
        System.out.println("Pics de température: " + 
            analyzer.findPeaks(temps));
        
        System.out.println("Variations: " + 
            analyzer.calculateVariations(temps));
    }
}
```

## Exercice 4 : Scoped Values avec Virtual Threads

* Objectif : Utiliser ScopedValue dans un contexte de Virtual Threads
* Squelette de code - Exercice 1 : Micro-service de traitement
```java
import java.time.Instant;
import java.util.*;
import java.util.concurrent.*;

public class RequestMicroService {

    // TODO: Déclarer les ScopedValues
    public static final ScopedValue<String> USER_ID = /* TODO */;
    public static final ScopedValue<String> REQUEST_ID = /* TODO */;
    public static final ScopedValue<String> TRACE_ID = /* TODO */;
    public static final ScopedValue<Instant> START_TIME = /* TODO */;
    
    /**
     * Traite 10 000 requêtes avec des Virtual Threads
     */
    public void processRequests(List<Request> requests) {
        System.out.println("Traitement de " + requests.size() + " requêtes...");
        
        // TODO: Créer un ExecutorService avec newVirtualThreadPerTaskExecutor()
        try (var executor = /* TODO */) {
            
            for (Request request : requests) {
                executor.submit(() -> {
                    // TODO: Créer un scope avec les 4 valeurs
                    ScopedValue.where(/* TODO */)
                               .where(/* TODO */)
                               .where(/* TODO */)
                               .where(/* TODO */)
                               .run(() -> {
                                   processRequest(request);
                               });
                });
            }
            
        } // Auto-close attend la fin de tous les threads
        
        System.out.println("Toutes les requêtes traitées !");
    }
    
    private void processRequest(Request request) {
        // TODO: Récupérer les valeurs du scope
        String userId = /* TODO */;
        String requestId = /* TODO */;
        
        log("Début du traitement");
        
        // Simuler différentes étapes
        validateRequest();
        enrichData();
        saveToDatabase();
        sendNotification();
        
        log("Traitement terminé");
    }
    
    private void validateRequest() {
        log("Validation...");
        simulateWork(10);
    }
    
    private void enrichData() {
        log("Enrichissement des données...");
        simulateWork(20);
    }
    
    private void saveToDatabase() {
        log("Sauvegarde en base...");
        simulateWork(30);
    }
    
    private void sendNotification() {
        log("Envoi notification...");
        simulateWork(15);
    }
    
    private void log(String message) {
        // TODO: Afficher le message avec USER_ID, REQUEST_ID et temps écoulé
        String userId = /* TODO */;
        String requestId = /* TODO */;
        Instant start = /* TODO */;
        long elapsed = /* TODO: calculer le temps écoulé en ms */;
        
        System.out.printf("[%s][%s][%dms] %s%n", 
            userId, requestId, elapsed, message);
    }
    
    private void simulateWork(int millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    
    // Classes de support
    record Request(String userId, String data) {
        public String generateRequestId() {
            return "REQ-" + UUID.randomUUID().toString().substring(0, 8);
        }
        
        public String generateTraceId() {
            return "TRACE-" + UUID.randomUUID().toString().substring(0, 8);
        }
    }
    
    // Tests
    public static void main(String[] args) {
        RequestMicroService service = new RequestMicroService();
        
        // TODO: Générer 10 000 requêtes
        List<Request> requests = new ArrayList<>();
        for (int i = 0; i < 10_000; i++) {
            requests.add(new Request("user" + (i % 100), "data-" + i));
        }
        
        // Mesurer le temps d'exécution
        long start = System.currentTimeMillis();
        service.processRequests(requests);
        long duration = System.currentTimeMillis() - start;
        
        System.out.println("Durée totale: " + duration + " ms");
        System.out.println("Requêtes/seconde: " + (10_000.0 / duration * 1000));
    }
}
```
* Squelette de code - Exercice 2 : Pipeline de données
```java
import java.time.ZoneId;
import java.util.*;
import java.util.concurrent.*;

public class DataPipeline {

    // TODO: Déclarer les ScopedValues pour le contexte
    public static final ScopedValue<String> ENVIRONMENT = /* TODO */;
    public static final ScopedValue<Locale> LOCALE = /* TODO */;
    public static final ScopedValue<ZoneId> TIMEZONE = /* TODO */;
    public static final ScopedValue<String> PIPELINE_ID = /* TODO */;
    
    /**
     * Exécute un pipeline de traitement de données en plusieurs étapes
     * Chaque étape s'exécute dans un Virtual Thread
     */
    public ProcessingResult executePipeline(RawData data, Context context) {
        // TODO: Créer le scope avec les valeurs du contexte
        return ScopedValue.where(/* TODO */)
                          .where(/* TODO */)
                          .where(/* TODO */)
                          .where(/* TODO */)
                          .call(() -> {
                              try (var scope = new StructuredTaskScope.ShutdownOnFailure()) {
                                  
                                  // TODO: Lancer les étapes en parallèle avec fork()
                                  var step1 = scope.fork(() -> extractData(data));
                                  var step2 = scope.fork(() -> validateData(data));
                                  var step3 = scope.fork(() -> enrichData(data));
                                  
                                  // TODO: Attendre que toutes les étapes se terminent
                                  scope.join();
                                  scope.throwIfFailed();
                                  
                                  // TODO: Combiner les résultats
                                  return combineResults(
                                      step1.get(),
                                      step2.get(),
                                      step3.get()
                                  );
                                  
                              } catch (InterruptedException | ExecutionException e) {
                                  throw new RuntimeException("Pipeline failed", e);
                              }
                          });
    }
    
    private ExtractedData extractData(RawData data) {
        logStep("EXTRACT", "Extraction des données brutes");
        
        // TODO: Utiliser le contexte (locale, timezone) pour le traitement
        String env = /* TODO */;
        Locale locale = /* TODO */;
        
        simulateWork(100);
        
        return new ExtractedData(data.content(), locale);
    }
    
    private ValidationResult validateData(RawData data) {
        logStep("VALIDATE", "Validation des données");
        
        // TODO: Validation dépendant de l'environnement
        String env = /* TODO */;
        boolean strictMode = env.equals("PRODUCTION");
        
        simulateWork(50);
        
        return new ValidationResult(true, "OK");
    }
    
    private EnrichedData enrichData(RawData data) {
        logStep("ENRICH", "Enrichissement des données");
        
        // TODO: Enrichissement avec les informations de contexte
        ZoneId timezone = /* TODO */;
        
        simulateWork(80);
        
        return new EnrichedData(data.content(), Map.of("timezone", timezone.toString()));
    }
    
    private ProcessingResult combineResults(
            ExtractedData extracted,
            ValidationResult validation,
            EnrichedData enriched) {
        
        logStep("COMBINE", "Combinaison des résultats");
        
        return new ProcessingResult(
            extracted,
            validation,
            enriched,
            "SUCCESS"
        );
    }
    
    private void logStep(String step, String message) {
        // TODO: Logger avec toutes les informations de contexte
        String pipelineId = /* TODO */;
        String env = /* TODO */;
        
        System.out.printf("[%s][%s][%s] %s%n",
            pipelineId, env, step, message);
    }
    
    private void simulateWork(int millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    
    // Classes de support
    record Context(String environment, Locale locale, ZoneId timezone) {}
    record RawData(String content) {}
    record ExtractedData(String data, Locale locale) {}
    record ValidationResult(boolean valid, String message) {}
    record EnrichedData(String data, Map<String, String> metadata) {}
    record ProcessingResult(
        ExtractedData extracted,
        ValidationResult validation,
        EnrichedData enriched,
        String status
    ) {}
    
    // Tests
    public static void main(String[] args) {
        DataPipeline pipeline = new DataPipeline();
        
        // TODO: Créer différents contextes et tester
        Context prodContext = new Context(
            "PRODUCTION",
            Locale.FRANCE,
            ZoneId.of("Europe/Paris")
        );
        
        Context devContext = new Context(
            "DEVELOPMENT",
            Locale.US,
            ZoneId.of("America/New_York")
        );
        
        RawData data = new RawData("Sample data to process");
        
        System.out.println("=== Pipeline PRODUCTION ===");
        ProcessingResult result1 = pipeline.executePipeline(data, prodContext);
        System.out.println("Résultat: " + result1);
        
        System.out.println("\n=== Pipeline DEVELOPMENT ===");
        ProcessingResult result2 = pipeline.executePipeline(data, devContext);
        System.out.println("Résultat: " + result2);
    }
}
```

* Squelette de code - Exercice 3 : Comparaison de performance
```java
import java.util.*;
import java.util.concurrent.*;

public class PerformanceComparison {

    private static final int NUM_TASKS = 100_000;
    
    // Approche 1: ThreadLocal avec Platform Threads
    static class ThreadLocalApproach {
        private static final ThreadLocal<String> context = new ThreadLocal<>();
        
        public void run() throws InterruptedException {
            // TODO: Créer un pool de platform threads
            ExecutorService executor = /* TODO: newFixedThreadPool */;
            
            long start = System.currentTimeMillis();
            
            for (int i = 0; i < NUM_TASKS; i++) {
                final int taskId = i;
                executor.submit(() -> {
                    context.set("task-" + taskId);
                    try {
                        processTask();
                    } finally {
                        context.remove();
                    }
                });
            }
            
            executor.shutdown();
            executor.awaitTermination(5, TimeUnit.MINUTES);
            
            long duration = System.currentTimeMillis() - start;
            System.out.println("ThreadLocal + Platform Threads: " + duration + " ms");
        }
        
        private void processTask() {
            String ctx = context.get();
            // Simuler du travail
            try {
                Thread.sleep(1);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
    
    // Approche 2: ScopedValue avec Virtual Threads
    static class ScopedValueApproach {
        public static final ScopedValue<String> CONTEXT = ScopedValue.newInstance();
        
        public void run() {
            // TODO: Créer un executor de virtual threads
            try (var executor = /* TODO */) {
                
                long start = System.currentTimeMillis();
                
                for (int i = 0; i < NUM_TASKS; i++) {
                    final int taskId = i;
                    executor.submit(() -> {
                        // TODO: Créer un scope et exécuter la tâche
                        ScopedValue.where(/* TODO */)
                                   .run(() -> processTask());
                    });
                }
                
                long duration = System.currentTimeMillis() - start;
                System.out.println("ScopedValue + Virtual Threads: " + duration + " ms");
            }
        }
        
        private void processTask() {
            String ctx = /* TODO: récupérer du scope */;
            // Simuler du travail
            try {
                Thread.sleep(1);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
    
    public static void main(String[] args) throws InterruptedException {
        System.out.println("Comparaison de performance avec " + NUM_TASKS + " tâches\n");
        
        // TODO: Tester l'approche ThreadLocal
        System.out.println("Test 1: ThreadLocal + Platform Threads");
        ThreadLocalApproach approach1 = new ThreadLocalApproach();
        approach1.run();
        
        // Pause entre les tests
        Thread.sleep(1000);
        
        // TODO: Tester l'approche ScopedValue
        System.out.println("\nTest 2: ScopedValue + Virtual Threads");
        ScopedValueApproach approach2 = new ScopedValueApproach();
        approach2.run();
        
        System.out.println("\n=== Résultats ===");
        System.out.println("Comparez les temps d'exécution et l'utilisation mémoire");
    }
}
```

## Exercice 5 : Markdown Documentation Comments (Preview)

* Squelette de code
```java
/// # Calculatrice Avancée
///
/// Cette classe fournit des opérations mathématiques avancées avec
/// support des **types primitifs** et des **nombres complexes**.
///
/// ## Fonctionnalités
/// - Opérations de base (addition, soustraction, multiplication, division)
/// - Fonctions trigonométriques
/// - Calculs statistiques
///
/// ## Exemple d'utilisation
/// ```java
/// Calculator calc = new Calculator();
/// double result = calc.add(5.0, 3.0);
/// System.out.println(result); // 8.0
/// ```
///
/// @since Java 25
/// @author Votre Nom
public class Calculator {

    /// TODO: Documenter cette méthode avec Markdown
    /// Inclure:
    /// - Description de la méthode
    /// - Exemple de code
    /// - Note sur les cas particuliers (division par zéro)
    /// - Liens vers d'autres méthodes
    /// 
    /// @param a le premier nombre
    /// @param b le deuxième nombre
    /// @param operation l'opération à effectuer (`+`, `-`, `*`, `/`)
    /// @return le résultat du calcul
    /// @throws IllegalArgumentException si l'opération est inconnue
    /// @throws ArithmeticException si division par zéro
    public double calculate(double a, double b, String operation) {
        // TODO: Implémenter
        return 0.0;
    }
    
    /// TODO: Documenter avec Markdown
    /// Inclure:
    /// - Formule mathématique en Markdown
    /// - Tableau avec les valeurs remarquables (0°, 30°, 45°, 60°, 90°)
    /// - Exemple avec résultat
    /// 
    /// @param angleDegrees l'angle en degrés
    /// @return le sinus de l'angle
    public double sin(double angleDegrees) {
        // TODO: Implémenter
        return 0.0;
    }
    
    /// TODO: Documenter avec Markdown
    /// Calculer la moyenne d'une liste de nombres
    /// Inclure:
    /// - Description avec formule en Markdown
    /// - Liste des étapes de calcul
    /// - Exemple avec plusieurs nombres
    /// - Warning sur les listes vides
    /// 
    /// @param numbers la liste des nombres (ne doit pas être vide)
    /// @return la moyenne arithmétique
    /// @throws IllegalArgumentException si la liste est vide
    public double average(List<Double> numbers) {
        // TODO: Implémenter
        return 0.0;
    }
    
    /// TODO: Documenter avec Markdown
    /// Calculer l'écart-type d'une liste de nombres
    /// Inclure:
    /// - Explication de ce qu'est l'écart-type
    /// - Formule mathématique en Markdown avec **σ** (sigma)
    /// - Code example avec interprétation du résultat
    /// - Note sur la différence entre écart-type de population vs échantillon
    /// 
    /// @param numbers la liste des nombres
    /// @param sample `true` pour un échantillon, `false` pour une population
    /// @return l'écart-type
    public double standardDeviation(List<Double> numbers, boolean sample) {
        // TODO: Implémenter
        return 0.0;
    }
    
    // TODO: Ajouter une classe interne ComplexNumber et la documenter en Markdown
    // avec:
    // - Description des nombres complexes
    // - Schéma ASCII du plan complexe
    // - Exemples d'opérations
    
    /// TODO: Classe représentant un nombre complexe
    /// 
    /// Un nombre complexe est de la forme `a + bi` où:
    /// - `a` est la partie réelle
    /// - `b` est la partie imaginaire
    /// - `i` est l'unité imaginaire (i² = -1)
    /// 
    /// ## Représentation dans le plan complexe
    /// ```
    ///     Im
    ///     ^
    ///     |
    ///     |  • (a, b)
    ///     |
    ///     +--------> Re
    /// ```
    /// 
    /// @param real la partie réelle
    /// @param imaginary la partie imaginaire
    public record ComplexNumber(double real, double imaginary) {
        
        /// TODO: Documenter l'addition de nombres complexes
        /// Inclure la formule: `(a + bi) + (c + di) = (a+c) + (b+d)i`
        public ComplexNumber add(ComplexNumber other) {
            // TODO: Implémenter
            return null;
        }
        
        /// TODO: Documenter la multiplication
        /// Inclure la formule développée
        public ComplexNumber multiply(ComplexNumber other) {
            // TODO: Implémenter
            return null;
        }
        
        /// TODO: Documenter le module (magnitude)
        /// Formule: |z| = √RéessayerCette réponse a été interrompue car Claude a atteint sa longueur maximale de message. Cliquez sur continuer pour permettre à Claude de poursuivre.ContinuerClaude peut faire des erreurs. Assurez-vous de vérifier ses réponses.
```
# OLD PART, TODO needs to see what to keep
## Exercise 1 – Flexible Constructors (JEP 513)
* Validate a field before calling super().
* In `EmployeeTest`, enable the test `super_must_not_be_called_if_validation_fails`: ensure super() is not called if validation fails.
* Make changes in `Employee` so that the test passes 


## Exercise 2 – Pattern matching on primitives - JEP 507
* In `AnalyzeObject`, replace the casting to int by pattern matching on primitive with `switch`
> TODO à enrichir customiser

## Exercise 3 - Compact program - JEP 512

* Compile & run existing `SayHello` class
```
cd src/main/java/org/example
$HOME/Apps/jdk/jdk-25/bin/javac.exe SayHello.java
$HOME/Apps/jdk/jdk-25/bin/java.exe SayHello.java
#  Hello World!
```

* Simplify SayHello so that there is not explicit class
* Output should be the same when running `SayHello` class

## Exercise 4 - Scoped values - JEP 506

> Virtual threads support ThreadLocal  just like platform threads. Each virtual thread has its own  map.
>
> • 	However, because virtual threads are cheap and numerous (you can have millions), using  as a cache (e.g. for expensive objects like ) is usually not effective. The thread may live only a few milliseconds, so the cached object is discarded immediately.
>
> • 	The JDK docs explicitly warn: use  with care in virtual threads.

* `LegacyScopedUserExample` uses `ThreadLocal`. Update it so that it uses `ScopedValue`
* 