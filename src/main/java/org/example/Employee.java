package org.example;

public class Employee extends Person{
    public static final String EMPLOYEE_PREFIX_ID = "EMP-";
    final String payrollId;

    public Employee(String name, String payrollId) {
        super(name);
        validate(payrollId);
        this.payrollId = payrollId;
    }

    private static void validate(String payrollId) {
        if (!payrollId.startsWith(EMPLOYEE_PREFIX_ID)) {
            throw new IllegalArgumentException("Invalid payrollId");
        }
    }

}
