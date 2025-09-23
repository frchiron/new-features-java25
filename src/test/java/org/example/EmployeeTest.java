package org.example;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayNameGeneration;
import org.junit.jupiter.api.DisplayNameGenerator;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayNameGeneration(DisplayNameGenerator.ReplaceUnderscores.class)
public class EmployeeTest {

    @Disabled
    @Test
    void super_must_not_be_called_if_validation_fails() {
        Person.reset();
        assertThrows(IllegalArgumentException.class,
                () -> new Employee("Alice", "BAD-123"));
        assertFalse(Person.superCalled.get());
    }

    @Test
    void super_must_be_called_if_validation_passes() {
        Person.reset();
        Employee emp = new Employee("Bob", "EMP-123");
        assertTrue(Person.superCalled.get());
        assertEquals("EMP-123", emp.payrollId);
    }

}
