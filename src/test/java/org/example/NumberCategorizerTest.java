package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayNameGeneration;
import org.junit.jupiter.api.DisplayNameGenerator;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayNameGeneration(DisplayNameGenerator.ReplaceUnderscores.class)
class NumberCategorizerTest {

    private NumberCategorizer numberCategorizer;

    @BeforeEach
     void setup(){
         numberCategorizer = new NumberCategorizer();
    }

    @ParameterizedTest
    @CsvSource({"5,very small",
            "9,very small",
            "10,small",
            "25,small"
    })
    void categorize_byte_small_or_very_small(int input, String expectedType) {
        assertEquals(expectedType, numberCategorizer.categorizeNumber((byte) input));
    }

    @ParameterizedTest
    @CsvSource({"-100,negative short",
            "2,positive short"
    })
    void categorize_short(int input, String expectedType) {
        assertEquals(expectedType, numberCategorizer.categorizeNumber((short) input));
    }

    @ParameterizedTest
    @CsvSource({"42,positive integer",
            "-29,negative integer"
    })
    void categorize_integer(int input, String expectedType) {
        assertEquals(expectedType, numberCategorizer.categorizeNumber(input));
    }

    @ParameterizedTest
    @CsvSource({"123456789,odd long",
            "123456790,even long"
    })
    void categorize_long(long input, String expectedType) {
        assertEquals(expectedType, numberCategorizer.categorizeNumber(input));
    }

    @ParameterizedTest
    @CsvSource({"3.14,positive simple-precision decimal",
            "-3.14,negative simple-precision decimal"
    })
    void categorize_float(float input, String expectedType) {
        assertEquals(expectedType, numberCategorizer.categorizeNumber(input));
    }

    @ParameterizedTest
    @CsvSource({"2.718281828,positive double-precision decimal",
            "-2.718281828,negative double-precision decimal"
    })
    void categorize_double(double input, String expectedType) {
        assertEquals(expectedType, numberCategorizer.categorizeNumber(input));
    }

    @ParameterizedTest
    @CsvSource({"10,5,+,15",
            "3,4,-,-1",
            "3,12,*,36",
            "41,4,/,10",
    })
    void returns_calculation_when_ints(int firstOperand, int secondOperand, String operation, double expectedResult){
        assertEquals(expectedResult,numberCategorizer.calculate(firstOperand, secondOperand, operation));
    }

    // TODO results are incorrect , we need to update them
    @ParameterizedTest
    @CsvSource({"10.26556,5.26556,+,15",
            "3.89,4.1,-,-1",
            "3.02,12.45,*,36",
            "41.9,4.45545,/,10",
    })
    void returns_calculation_when_double(double firstOperand, double secondOperand, String operation, double expectedResult){
        assertEquals(expectedResult,numberCategorizer.calculate(firstOperand, secondOperand, operation));
    }

}