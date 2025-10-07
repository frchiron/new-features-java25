# Kata Java 25 : New Features

Simple project to showcase the features of Java 25.

There is no connection between the different exercises; you can complete them in any order.

## Table of contents


- [Pre-requisites](#Pre-requisites)
- [Exercise 1 : Primitive Types in Patterns (Preview)](#exercise-1--primitive-types-in-patterns-preview)
- [Exercise 2 : Flexible Constructor Bodies (Preview)](#exercise-2--flexible-constructor-bodies-preview)
- [Exercice 3 : Stream Gatherers (Finalisation)](#exercice-3--stream-gatherers-finalisation)
- [Exercice 4 : Scoped Values avec Virtual Threads](#exercise-4--scoped-values-with-virtual-threads)
- [Exercise 5 : Markdown Documentation Preview (Preview)](#exercice-5--markdown-documentation-comments-preview)
- [Exercise 6 : Compact Program](#exercise-6---compact-program---jep-512)
- [Exercice 7 : Unnamed variables](#exercise-7---unnamed-variables)
- [Exercice 8 : Modules Import](#exercise-8---modules-import)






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
    } 
    return "not an int";
}
```
* With Java 25
```java
public String categorizeNumber(Object obj) {
    return switch (obj) {
        case int i when i < 0 -> "negative";
        case int i when i == 0 -> "zero";
        case int i -> "positive";
        default -> "not an int";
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

* With Java 25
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
* You can refer also to https://blog.sciam.fr/2025/04/03/gatherers-java24.html for detailed explanations and examples(in french)

### How it works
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
* With Java 25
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
>    * complete `averageByWindow` method using `Gatherers.windowSliding`
>    * complete `findIncreasingSequences` method using custom Gatherers

## Exercise 4 : Scoped Values with Virtual Threads

**Objective : Use ScopedValue in Virtual Threads context**

* see https://openjdk.org/jeps/506

### How it works

* Before Java 25 -> See `OldWayThreadLocal`
* With Java 25 -> see `NewWayScopedValue` for a detailed example. Below a simple example `ScopedValueExample` :

```
import java.lang.ScopedValue;

public class ScopedValueExample {
    // Déclaration d’une scoped value (statique et finale, comme un ThreadLocal)
    static final ScopedValue<String> USERNAME = ScopedValue.newInstance();

    public static void main(String[] args) {
        // Définir une valeur pour ce scope
        ScopedValue.where(USERNAME, "Freddy").run(() -> {
            doSomething();
        });

        // Ici USERNAME n’existe plus (hors scope) :
        System.out.println("Outside scope: " + USERNAME.isBound()); // false
    }

    static void doSomething() {
        System.out.println("User: " + USERNAME.get()); // "Freddy"

        // On peut ouvrir un sous-scope avec une autre valeur
        ScopedValue.where(USERNAME, "Admin").run(() -> {
            System.out.println("Sub-scope user: " + USERNAME.get()); // "Admin"
        });

        System.out.println("Back to parent scope: " + USERNAME.get()); // "Freddy"
    }
}
```

### Action

> Update `OrderMicroService`

## Exercice 5 : Markdown Documentation Comments (Preview)


### How it works

* Before Java 25: see `UserWithOldDocumentation`
* With Java 25: see `UserWithNewDocumentation`

### Action 

* Update `Product` class


## Exercise 6 - Compact program - JEP 512

* Compile & run existing `SayHello` class
```
cd src/main/java/org/example
$HOME/Apps/jdk/jdk-25/bin/javac.exe SayHello.java
$HOME/Apps/jdk/jdk-25/bin/java.exe SayHello.java
#  Hello World!
```

* Simplify `SayHello` so that there is not explicit class
* Output should be the same when running `SayHello` class


## Exercise 7 - Unnamed variables
**Objective : Use `_` for unused variables**

* see https://openjdk.org/jeps/456

> TODO

## Exercise 8 - Modules import
**Objective : Avoid multiple `import .` instructions**

* see https://openjdk.org/jeps/511

### How it works

* Before Java 25
```Java
import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;
import java.util.Set;
import java.util.HashSet;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import java.time.LocalDate;
```
* With Java 25

```Java
// Cela importe tous les packages exportés du module java.base
import module java.base;
```
### Action

Update `UserService` to use `import module ...` only

