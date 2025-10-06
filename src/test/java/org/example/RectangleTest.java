package org.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

public class RectangleTest {

    @Test
    void initialize_rectangle(){
        Rectangle r1 = new Rectangle(5.0, 3.0);
        assertEquals("Rectangle[width=5.00, height=3.00, area=15.00, perimeter=16.00]",r1.toString());
    }

    @Test
    void initialize_square(){
        Rectangle r1 = new Rectangle(4.0);
        assertEquals("Rectangle[width=4.00, height=4.00, area=16.00, perimeter=16.00]",r1.toString());
    }

    @ParameterizedTest
    @CsvSource({"-5.0,3.0",
            "5.0,-3.0"
    })
    void returns_error_when_negative_width_or_height(double width, double height){
        IllegalArgumentException illegalArgumentException = assertThrows(IllegalArgumentException.class, () -> new Rectangle(width, height));
        assertEquals("Dimensions must be positive",illegalArgumentException.getMessage());
    }

}
