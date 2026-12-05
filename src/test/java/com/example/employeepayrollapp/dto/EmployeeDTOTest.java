
package com.example.employeepayrollapp.dto;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EmployeeDTOTest {

    @Test
    void testDefaultConstructor() {
        EmployeeDTO employee = new EmployeeDTO();

        assertNull(employee.getName());
        assertEquals(0.0, employee.getSalary());
    }

    @Test
    void testParameterizedConstructor() {
        EmployeeDTO employee =
                new EmployeeDTO("Navya", 50000);

        assertEquals("Navya", employee.getName());
        assertEquals(50000, employee.getSalary());
    }

    @Test
    void testGetName() {
        EmployeeDTO employee =
                new EmployeeDTO("Rahul", 40000);

        assertEquals("Rahul", employee.getName());
    }

    @Test
    void testSetName() {
        EmployeeDTO employee = new EmployeeDTO();

        employee.setName("Priya");

        assertEquals("Priya", employee.getName());
    }

    @Test
    void testGetSalary() {
        EmployeeDTO employee =
                new EmployeeDTO("Navya", 60000);

        assertEquals(60000, employee.getSalary());
    }

    @Test
    void testSetSalary() {
        EmployeeDTO employee = new EmployeeDTO();

        employee.setSalary(75000);

        assertEquals(75000, employee.getSalary());
    }

    @Test
    void testZeroSalary() {
        EmployeeDTO employee =
                new EmployeeDTO("Navya", 0);

        assertEquals(0, employee.getSalary());
    }

    @Test
    void testNegativeSalary() {
        EmployeeDTO employee =
                new EmployeeDTO("Navya", -5000);

        assertEquals(-5000, employee.getSalary());
    }

    @Test
    void testNullName() {
        EmployeeDTO employee =
                new EmployeeDTO(null, 50000);

        assertNull(employee.getName());
    }

    @Test
    void testEmptyName() {
        EmployeeDTO employee =
                new EmployeeDTO("", 50000);

        assertEquals("", employee.getName());
    }
}
