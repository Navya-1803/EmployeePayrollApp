
package com.example.employeepayrollapp.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EmployeePayrollDataTest {

    @Test
    void testDefaultConstructor() {
        EmployeePayrollData employee =
                new EmployeePayrollData();

        assertNull(employee.getName());
        assertEquals(0.0, employee.getSalary());
    }

    @Test
    void testParameterizedConstructor() {
        EmployeePayrollData employee =
                new EmployeePayrollData("Navya", 50000);

        assertEquals("Navya", employee.getName());
        assertEquals(50000, employee.getSalary());
    }

    @Test
    void testGetName() {
        EmployeePayrollData employee =
                new EmployeePayrollData("Rahul", 40000);

        assertEquals("Rahul", employee.getName());
    }

    @Test
    void testSetName() {
        EmployeePayrollData employee =
                new EmployeePayrollData();

        employee.setName("Priya");

        assertEquals("Priya", employee.getName());
    }

    @Test
    void testGetSalary() {
        EmployeePayrollData employee =
                new EmployeePayrollData("Navya", 60000);

        assertEquals(60000, employee.getSalary());
    }

    @Test
    void testSetSalary() {
        EmployeePayrollData employee =
                new EmployeePayrollData();

        employee.setSalary(75000);

        assertEquals(75000, employee.getSalary());
    }

    @Test
    void testUpdateEmployeeDetails() {
        EmployeePayrollData employee =
                new EmployeePayrollData("Navya", 50000);

        employee.setName("Priya");
        employee.setSalary(80000);

        assertEquals("Priya", employee.getName());
        assertEquals(80000, employee.getSalary());
    }

    @Test
    void testZeroSalary() {
        EmployeePayrollData employee =
                new EmployeePayrollData("Navya", 0);

        assertEquals(0, employee.getSalary());
    }

    @Test
    void testNegativeSalary() {
        EmployeePayrollData employee =
                new EmployeePayrollData("Navya", -1000);

        assertEquals(-1000, employee.getSalary());
    }

    @Test
    void testNullName() {
        EmployeePayrollData employee =
                new EmployeePayrollData(null, 50000);

        assertNull(employee.getName());
    }
}
