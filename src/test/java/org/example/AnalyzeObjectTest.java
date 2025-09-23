package org.example;

import org.junit.jupiter.api.Test;

import static org.example.AnalyzeObject.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class AnalyzeObjectTest {

    @Test
    void testPositiveInt() {
        assertEquals("positive int", describe(42));
    }

    @Test
    void testNonPositiveInt() {
        assertEquals("non-positive int", describe(0));
    }

    @Test
    void testUnknown() {
        assertEquals("unknown", describe("hello"));
    }

}
