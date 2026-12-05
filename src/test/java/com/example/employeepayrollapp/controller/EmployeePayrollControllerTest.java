
package com.example.employeepayrollapp.controller;

import com.example.employeepayrollapp.dto.EmployeeDTO;
import com.example.employeepayrollapp.model.EmployeePayrollData;
import com.example.employeepayrollapp.service.EmployeePayrollService;

import com.fasterxml.jackson.databind.ObjectMapper;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(EmployeePayrollController.class)
class EmployeePayrollControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private EmployeePayrollService employeePayrollService;

    @Test
    void testGetEmployees() throws Exception {

        List<EmployeePayrollData> employees = List.of(
                new EmployeePayrollData("Navya", 50000),
                new EmployeePayrollData("Rahul", 40000)
        );

        when(employeePayrollService.getAllEmployees())
                .thenReturn(employees);

        mockMvc.perform(get("/employeepayrollservice/"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].name").value("Navya"))
                .andExpect(jsonPath("$[0].salary").value(50000))
                .andExpect(jsonPath("$[1].name").value("Rahul"));

        verify(employeePayrollService).getAllEmployees();
    }

    @Test
    void testGetEmployeesWhenEmpty() throws Exception {

        when(employeePayrollService.getAllEmployees())
                .thenReturn(List.of());

        mockMvc.perform(get("/employeepayrollservice/"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(0));
    }

    @Test
    void testGetEmployeeById() throws Exception {

        mockMvc.perform(get("/employeepayrollservice/get/1"))
                .andExpect(status().isOk())
                .andExpect(content().string("GET Employee with ID: 1"));
    }

    @Test
    void testGetEmployeeWithDifferentId() throws Exception {

        mockMvc.perform(get("/employeepayrollservice/get/100"))
                .andExpect(status().isOk())
                .andExpect(content().string("GET Employee with ID: 100"));
    }

    @Test
    void testCreateEmployee() throws Exception {

        EmployeeDTO dto =
                new EmployeeDTO("Navya", 50000);

        EmployeePayrollData employee =
                new EmployeePayrollData("Navya", 50000);

        when(employeePayrollService.createEmployee(
                any(EmployeeDTO.class)))
                .thenReturn(employee);

        mockMvc.perform(post("/employeepayrollservice/create")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Navya"))
                .andExpect(jsonPath("$.salary").value(50000));

        verify(employeePayrollService)
                .createEmployee(any(EmployeeDTO.class));
    }

    @Test
    void testCreateEmployeeWithZeroSalary() throws Exception {

        EmployeeDTO dto =
                new EmployeeDTO("Rahul", 0);

        EmployeePayrollData employee =
                new EmployeePayrollData("Rahul", 0);

        when(employeePayrollService.createEmployee(
                any(EmployeeDTO.class)))
                .thenReturn(employee);

        mockMvc.perform(post("/employeepayrollservice/create")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.salary").value(0));
    }

    @Test
    void testUpdateEmployee() throws Exception {

        EmployeeDTO dto =
                new EmployeeDTO("Priya", 80000);

        EmployeePayrollData updatedEmployee =
                new EmployeePayrollData("Priya", 80000);

        when(employeePayrollService.updateEmployee(
                any(EmployeeDTO.class)))
                .thenReturn(updatedEmployee);

        mockMvc.perform(put("/employeepayrollservice/update")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Priya"))
                .andExpect(jsonPath("$.salary").value(80000));

        verify(employeePayrollService)
                .updateEmployee(any(EmployeeDTO.class));
    }

    @Test
    void testDeleteEmployee() throws Exception {

        mockMvc.perform(delete("/employeepayrollservice/delete/1"))
                .andExpect(status().isOk())
                .andExpect(content().string(
                        "DELETE Request Successful: 1"));
    }

    @Test
    void testDeleteEmployeeWithDifferentId() throws Exception {

        mockMvc.perform(delete("/employeepayrollservice/delete/100"))
                .andExpect(status().isOk())
                .andExpect(content().string(
                        "DELETE Request Successful: 100"));
    }
}
