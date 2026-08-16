package com.example.employeepayrollapp.controller;

import com.example.employeepayrollapp.dto.EmployeeDTO;
import com.example.employeepayrollapp.model.EmployeePayrollData;
import com.example.employeepayrollapp.service.EmployeePayrollService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employeepayrollservice")
public class EmployeePayrollController {

    private final EmployeePayrollService employeePayrollService;

    public EmployeePayrollController(EmployeePayrollService employeePayrollService){
        this.employeePayrollService = employeePayrollService;
    }

    @GetMapping("/")
    public List<EmployeePayrollData> getEmployees(){
        return employeePayrollService.getAllEmployees();
    }

    @GetMapping("/get/{id}")
    public String getEmployee(@PathVariable int id){
        return "GET Employee with ID: " + id;
    }

    @PostMapping("/create")
    public EmployeePayrollData createEmployee(@RequestBody EmployeeDTO employeeDTO){
        return employeePayrollService.createEmployee(employeeDTO);
    }

    @PutMapping("/update")
    public EmployeePayrollData updateEmployee(@RequestBody EmployeeDTO employeeDTO){
        return  employeePayrollService.updateEmployee(employeeDTO);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteEmployee(@PathVariable int id){
        return "DELETE Request Successful: " + id;
    }
}

