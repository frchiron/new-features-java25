package org.example;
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
            // case byte b when /* TODO */ -> /* TODO */;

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