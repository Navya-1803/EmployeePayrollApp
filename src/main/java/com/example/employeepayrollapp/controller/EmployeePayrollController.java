package com.example.employeepayrollapp.controller;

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
    public String createEmployee(@RequestBody String employee){
        return "POST Request Successful: " + employee;
    }

    @PutMapping("/update")
    public String updateEmployee(@RequestBody String employee){
        return "PUT Request Successful: " + employee;
    }

    @DeleteMapping("/delete/{id}")
    public String deleteEmployee(@PathVariable int id){
        return "DELETE Request Successful: " + id;
    }
}

