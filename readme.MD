# Project to sample Java 25 features


## Disclaimer

> TODO explain how to enable preview mode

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