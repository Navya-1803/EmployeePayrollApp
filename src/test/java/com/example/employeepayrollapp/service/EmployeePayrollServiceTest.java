
package com.example.employeepayrollapp.service;

import com.example.employeepayrollapp.dto.EmployeeDTO;
import com.example.employeepayrollapp.model.EmployeePayrollData;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class EmployeePayrollServiceTest {

    private EmployeePayrollService employeePayrollService;

    @BeforeEach
    void setUp() {
        employeePayrollService = new EmployeePayrollService();
    }

    @Test
    void testCreateEmployee() {
        EmployeeDTO dto =
                new EmployeeDTO("Navya", 50000);

        EmployeePayrollData employee =
                employeePayrollService.createEmployee(dto);

        assertNotNull(employee);
        assertEquals("Navya", employee.getName());
        assertEquals(50000, employee.getSalary());
    }

    @Test
    void testCreateEmployeeWithZeroSalary() {
        EmployeeDTO dto =
                new EmployeeDTO("Rahul", 0);

        EmployeePayrollData employee =
                employeePayrollService.createEmployee(dto);

        assertEquals("Rahul", employee.getName());
        assertEquals(0, employee.getSalary());
    }

    @Test
    void testCreateMultipleEmployees() {
        employeePayrollService.createEmployee(
                new EmployeeDTO("Navya", 50000));

        employeePayrollService.createEmployee(
                new EmployeeDTO("Rahul", 40000));

        employeePayrollService.createEmployee(
                new EmployeeDTO("Priya", 60000));

        assertEquals(3,
                employeePayrollService.getAllEmployees().size());
    }

    @Test
    void testGetAllEmployees() {
        employeePayrollService.createEmployee(
                new EmployeeDTO("Navya", 50000));

        employeePayrollService.createEmployee(
                new EmployeeDTO("Rahul", 40000));

        List<EmployeePayrollData> employees =
                employeePayrollService.getAllEmployees();

        assertNotNull(employees);
        assertEquals(2, employees.size());
    }

    @Test
    void testGetAllEmployeesWhenEmpty() {
        List<EmployeePayrollData> employees =
                employeePayrollService.getAllEmployees();

        assertNotNull(employees);
        assertTrue(employees.isEmpty());
    }

    @Test
    void testVerifyEmployeeDetailsAfterCreation() {
        employeePayrollService.createEmployee(
                new EmployeeDTO("Navya", 50000));

        EmployeePayrollData employee =
                employeePayrollService.getAllEmployees().get(0);

        assertEquals("Navya", employee.getName());
        assertEquals(50000, employee.getSalary());
    }

    @Test
    void testUpdateEmployee() {
        EmployeeDTO dto =
                new EmployeeDTO("Priya", 80000);

        EmployeePayrollData employee =
                employeePayrollService.updateEmployee(dto);

        assertNotNull(employee);
        assertEquals("Priya", employee.getName());
        assertEquals(80000, employee.getSalary());
    }

    @Test
    void testUpdateEmployeeWithZeroSalary() {
        EmployeeDTO dto =
                new EmployeeDTO("Rahul", 0);

        EmployeePayrollData employee =
                employeePayrollService.updateEmployee(dto);

        assertEquals("Rahul", employee.getName());
        assertEquals(0, employee.getSalary());
    }

    @Test
    void testUpdateReturnsNewObject() {
        EmployeeDTO dto =
                new EmployeeDTO("Navya", 50000);

        EmployeePayrollData employee1 =
                employeePayrollService.updateEmployee(dto);

        EmployeePayrollData employee2 =
                employeePayrollService.updateEmployee(dto);

        assertNotSame(employee1, employee2);
    }

    @Test
    void testUpdateDoesNotModifyEmployeeList() {
        employeePayrollService.createEmployee(
                new EmployeeDTO("Navya", 50000));

        EmployeeDTO updatedDTO =
                new EmployeeDTO("Priya", 80000);

        employeePayrollService.updateEmployee(updatedDTO);

        List<EmployeePayrollData> employees =
                employeePayrollService.getAllEmployees();

        assertEquals(1, employees.size());
        assertEquals("Navya", employees.get(0).getName());
        assertEquals(50000, employees.get(0).getSalary());
    }

    @Test
    void testCreateEmployeeWithEmptyName() {
        EmployeePayrollData employee =
                employeePayrollService.createEmployee(
                        new EmployeeDTO("", 50000));

        assertEquals("", employee.getName());
    }
}
