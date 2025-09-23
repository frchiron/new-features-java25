package org.example;

public class AnalyzeObject {

    static String describe(Object o) {
        if (o instanceof Integer) {
            int i = (Integer) o; // TODO needs to be removed
            return i > 0 ? "positive int" : "non-positive int";
        }
        return "unknown";
    }
}
