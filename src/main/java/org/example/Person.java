package org.example;

public class Person {
    static final ThreadLocal<Boolean> superCalled = ThreadLocal.withInitial(() -> false);

    final String name;

    public Person(String name) {
        superCalled.set(true);
        this.name = name;
    }

    static void reset() {
        superCalled.set(false);
    }
}