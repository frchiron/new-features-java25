package org.example;
public class NumberCategorizer {
    /**
     * Categorize an object depending on its type & value
     * - byte: "very small" if < 10, "small" otherwise
     * - short: "positive short" or "negative short"
     * - int: "zero integer", "positive integer", "negative integer"
     * - long: "even long" or "odd long"
     * - float: "positive/negative single-precision decimal"
     * - double: "double-precision decimal" + sign
     */
    public String categorizeNumber(Object obj) {
        return switch (obj) {
            // TODO: Complete with patterns for byte
            // case byte b when /* TODO */ -> /* TODO */;

            // TODO: Complete with patterns for short

            // TODO: Complete with patterns for int

            // TODO: Complete with patterns for long (even/odd)

            // TODO: Complete with patterns for float

            // TODO: Complete with patterns for double

            default -> "unsupported type";
        };
    }

    /**
     * Computes a mathematical operation on two numeric objects
     * Returns the result as a double
     */
    public double calculate(Object a, Object b, String operation) {
        // TODO: Use pattern matching to extract values
        // and perform the requested operation (+, -, *, /)
        return switch (a) {
            // TODO: Implement
            default -> 0.0;
        };
    }

}