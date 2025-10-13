package org.example.exercise1;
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
            case byte number when number < 10 -> "very small";
            case byte number when number >=10 -> "small";
            case short number when number < 0 -> "negative short";
            case short number when number >= 0 -> "positive short";
            case int number when number == 0 -> "zero integer";
            case int number when number < 0 -> "negative integer";
            case int number when number > 0 -> "positive integer";
            case long number when number%2== 0 -> "even long";
            case long number when number%2!= 0 -> "odd long";
            case float number when number < 0 -> "negative single-precision decimal";
            case float number when number >= 0 -> "positive single-precision decimal";
            case double number when number < 0 -> "negative double-precision decimal";
            case double number when number >= 0 -> "positive double-precision decimal";
            default -> "unsupported type";
        };
    }

}