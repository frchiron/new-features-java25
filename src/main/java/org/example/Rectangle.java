package org.example;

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
        if (/* TODO */ true) {
            throw new IllegalArgumentException("Les dimensions doivent être positives");
        }

        // TODO: Calculs préliminaires
        double calculatedArea = -1/* TODO */;
        double calculatedPerimeter = -1/* TODO */;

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
        double normalizedSide = -1/* TODO: arrondir à 2 décimales */;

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