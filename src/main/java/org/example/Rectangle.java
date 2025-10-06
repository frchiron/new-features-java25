package org.example;

import java.math.BigDecimal;
import java.math.RoundingMode;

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
     */
    public Rectangle(double width, double height) {
        if (!validateDimensions(width,height)) {
            throw new IllegalArgumentException("Dimensions must be positive");
        }

        double calculatedArea = computeArea(width,height)/* TODO */;
        double calculatedPerimeter = computePerimeter(width,height)/* TODO */;

        super(); // Explicit call after processing

        this.width = width;
        this.height = height;
        this.area = calculatedArea;
        this.perimeter = calculatedPerimeter;
    }

    private static double computePerimeter(double width, double height) {
        return 2*width+2*height;
    }

    private static double computeArea(double width, double height) {
        return width * height;
    }

    private static boolean validateDimensions(double width, double height) {
        return width > 0 && height > 0;
    }

    /**
     * Constructor for a square (delegation using this())
     * BEFORE this():
     * - Validate that side > 0
     * - Calculate the normalized side (rounded to 2 decimal places)
     */
    public Rectangle(double side) {
        // TODO: Validation
        if (side <= 0){
            throw new IllegalArgumentException("Dimensions must be positive");
        }
        
        this(side, side);
    }
    
    @Override
    public String toString() {
        return "Rectangle[width=%.2f, height=%.2f, area=%.2f, perimeter=%.2f]"
                .formatted(width, height, area, perimeter);
    }

}