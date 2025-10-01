package org.example;

public class Rectangle {
    private final double width;
    private final double height;
    private final double area;
    private final double perimeter;
    /**
     * Constructor with validation and preliminary calculations
     * BEFORE super():
     * - Validate that width and height are > 0
     * - Calculate the area
     * - Calculate the perimeter
     * - Optionally log the creation
     */
    public Rectangle(double width, double height) {
        // TODO: Validate dimensions
        if (/* TODO */ true) {
            throw new IllegalArgumentException("Dimensions must be positive");
        }

        // TODO: Preliminary calculations
        double calculatedArea = -1/* TODO */;
        double calculatedPerimeter = -1/* TODO */;

        // TODO: Optional logging
        System.out.println("Creating a rectangle...");

        super(); // Explicit call after processing

        this.width = width;
        this.height = height;
        this.area = calculatedArea;
        this.perimeter = calculatedPerimeter;
    }

    /**
     * Constructor for a square (delegation using this())
     * BEFORE this():
     * - Validate that side > 0
     * - Calculate the normalized side (rounded to 2 decimal places)
     */
    public Rectangle(double side) {
        // TODO: Validation

        // TODO: Normalization
        double normalizedSide = -1/* TODO: round to 2 decimal places */;

        this(normalizedSide, normalizedSide);
    }

    @Override
    public String toString() {
        return "Rectangle[width=%.2f, height=%.2f, area=%.2f, perimeter=%.2f]"
                .formatted(width, height, area, perimeter);
    }

    // Tests
    public static void main(String[] args) {
        // TODO: Test constructors
        Rectangle r1 = new Rectangle(5.0, 3.0);
        System.out.println(r1);

        Rectangle r2 = new Rectangle(4.0); // square
        System.out.println(r2);

        // TODO: Test error cases
        try {
            Rectangle r3 = new Rectangle(-5.0, 3.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Expected error: " + e.getMessage());
        }
    }

}