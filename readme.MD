# Kata Java 25 : New Features

Simple project to showcase the features of Java 25.

There is no connection between the different exercises; you can complete them in any order.

## Table of contents


- [Pre-requisites](#Pre-requisites)
- [Exercise 1 : Primitive Types in Patterns (Preview)](#exercise-1--primitive-types-in-patterns-preview)
- [Exercise 2 : Flexible Constructor Bodies (Preview)](#exercise-2--flexible-constructor-bodies-preview)
- [Exercice 3 : Stream Gatherers (Finalisation)](#exercice-3--stream-gatherers-finalisation)
- [Exercice 4 : Scoped Values avec Virtual Threads](#exercise-4--scoped-values-avec-virtual-threads)
- [Exercise 5 : Primitive Types in Patterns (Preview)](#exercise-1--primitive-types-in-patterns-preview)
- [Exercise 6 : Flexible Constructor Bodies (Preview)](#exercise-2--flexible-constructor-bodies-preview)
- [Exercice 7 : Stream Gatherers (Finalisation)](#exercice-3--stream-gatherers-finalisation)
- [Exercice 8 : Scoped Values avec Virtual Threads](#exercice-4--scoped-values-avec-virtual-threads)






## Pre-requisites

* Install JDK 25 and check `javac` returns 25 
  * see https://jdk.java.net/25/

```
$ javac -version
javac 25
```

## Exercise 1 : Primitive Types in Patterns (Preview)

**Objective : Use pattern matching with primitive types**
  * cf https://openjdk.org/jeps/488 

### How it works

* Before Java 25
```java
public String categorizeNumber(Object obj) {
    if (obj instanceof Integer) {
        int value = (Integer) obj;
        if (value < 0) return "negative";
        if (value == 0) return "zero";
        return "positive";
    } else if (obj instanceof Long) {
        long value = (Long) obj;
        if (value < 0) return "long negative";
        return "long positive";
    }
    return "not a number";
}
```
* After Java 25
```java
public String categorizeNumber(Object obj) {
    return switch (obj) {
        case int i when i < 0 -> "negative";
        case int i when i == 0 -> "zero";
        case int i -> "positive";
        case long l when l < 0 -> "long negative";
        case long l -> "long positive";
        default -> "not a number";
    };
}
```

### Action
> Update `NumberCategorizer` using primitive types in pattern, so that all tests in `NumberCategorizerTest` are successful



## Exercise 2 : Flexible Constructor Bodies (Preview)

**Objective : Use statements before call to super() or this()**

* see https://openjdk.org/jeps/513 

### How it work

* Before Java 25
```java
public class User {
    private final String username;
    private final String email;

    public User(String username, String email) {
        super();
        if (username == null || username.isBlank()) {
            throw new IllegalArgumentException("invalid username");
        }
        this.username = username;
        this.email = email;
    }
}
```

* After Java 25
```java
public class User {
    private final String username;
    private final String email;

    public User(String username, String email) {
        // Validation BEFORE super()
        if (username == null || username.isBlank()) {
            throw new IllegalArgumentException("invalid username");
        }
        String normalized = email.toLowerCase().trim();
        
        super();
        this.username = username;
        this.email = normalized;
    }
}
```
### Action 

> Update `Rectangle` so that all tests in `RectangleTest` are successful


## Exercice 3 : Stream Gatherers (Finalisation)

**Objective : Use new gathers for advanced stream operations**

* See https://openjdk.org/jeps/485

* Before Java 25
```java
public List<List<Integer>> fixedWindowManual(List<Integer> numbers, int size) {
List<List<Integer>> windows = new ArrayList<>();
for (int i = 0; i <= numbers.size() - size; i++) {
windows.add(numbers.subList(i, i + size));
}
return windows;
}
```
* After Java 25
```java
import java.util.stream.Gatherers;

public List<List<Integer>> fixedWindow(List<Integer> numbers, int size) {
return numbers.stream()
.gather(Gatherers.windowFixed(size))
.toList();
}
```
### Action

> Update `TemperatureAnalyzer` 


## Exercise 4 : Scoped Values with Virtual Threads

* Objective : Use ScopedValue in Virtual Threads context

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



## Exercise 6 - Compact program - JEP 512

* Compile & run existing `SayHello` class
```
cd src/main/java/org/example
$HOME/Apps/jdk/jdk-25/bin/javac.exe SayHello.java
$HOME/Apps/jdk/jdk-25/bin/java.exe SayHello.java
#  Hello World!
```

* Simplify SayHello so that there is not explicit class
* Output should be the same when running `SayHello` class



## Exercise 7 - Unnamed variables
**Objective : Use `_` for unused variables**

* see https://openjdk.org/jeps/456

> TODO

## Exercise 8 - Modules import
**Objective : Avoid multiple `import .` instructions**

* see https://openjdk.org/jeps/511

> TODO

# OLD PART, TODO needs to see what to keep
## Exercise 1 – Flexible Constructors (JEP 513)
* Validate a field before calling super().
* In `EmployeeTest`, enable the test `super_must_not_be_called_if_validation_fails`: ensure super() is not called if validation fails.
* Make changes in `Employee` so that the test passes 


## Exercise 2 – Pattern matching on primitives - JEP 507
* In `AnalyzeObject`, replace the casting to int by pattern matching on primitive with `switch`
> TODO à enrichir customiser


## Exercise 4 - Scoped values - JEP 506

> Virtual threads support ThreadLocal  just like platform threads. Each virtual thread has its own  map.
>
> • 	However, because virtual threads are cheap and numerous (you can have millions), using  as a cache (e.g. for expensive objects like ) is usually not effective. The thread may live only a few milliseconds, so the cached object is discarded immediately.
>
> • 	The JDK docs explicitly warn: use  with care in virtual threads.

* `LegacyScopedUserExample` uses `ThreadLocal`. Update it so that it uses `ScopedValue`
* 