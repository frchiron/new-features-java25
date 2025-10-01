package org.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class RectangleTest {

    @Test
    void initialize_rectangle(){
        Rectangle r1 = new Rectangle(5.0, 3.0);
        // TODO to complete with assertion on created rectangle
    }

    @Test
    void initialize_square(){
        Rectangle r1 = new Rectangle(4.0);
        // TODO to complete with assertion on created rectangle
    }

    @ParameterizedTest
    @CsvSource({"-5.0,3.0",
            "5.0,-3.0"
    })
    void returns_error_when_negative_width_or_height(double width, double height){
        IllegalArgumentException illegalArgumentException = assertThrows(IllegalArgumentException.class, () -> new Rectangle(width, height));

        assertEquals("Dimensions must be positive",illegalArgumentException.getMessage());
        Rectangle r1 = new Rectangle(-5.0, 3.0);
    }

}
