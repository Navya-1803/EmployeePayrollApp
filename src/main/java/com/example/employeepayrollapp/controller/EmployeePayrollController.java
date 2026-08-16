package com.example.employeepayrollapp.controller;

import com.example.employeepayrollapp.dto.EmployeeDTO;
import com.example.employeepayrollapp.model.EmployeePayrollData;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/employeepayrollservice")
public class EmployeePayrollController {

    @GetMapping("/")
    public String getEmployees(){
        return "GET Request Successful";
    }

    @GetMapping("/get/{id}")
    public String getEmployee(@PathVariable int id){
        return "GET Employee with ID: " + id;
    }

    @PostMapping("/create")
    public EmployeePayrollData createEmployee(@RequestBody EmployeeDTO employeeDTO){

        EmployeePayrollData employee = new EmployeePayrollData(employeeDTO.getName(), employeeDTO.getSalary());
        return employee;

    }

    @PutMapping("/update")
    public EmployeePayrollData updateEmployee(@RequestBody EmployeeDTO employeeDTO){
        EmployeePayrollData employee = new EmployeePayrollData(employeeDTO.getName(), employeeDTO.getSalary());
        return employee;
    }

    @DeleteMapping("/delete/{id}")
    public String deleteEmployee(@PathVariable int id){
        return "DELETE Request Successful: " + id;
    }
}

