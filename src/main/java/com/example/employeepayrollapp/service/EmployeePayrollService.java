package com.example.employeepayrollapp.service;

import com.example.employeepayrollapp.dto.EmployeeDTO;
import com.example.employeepayrollapp.model.EmployeePayrollData;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.ArrayList;
import java.util.List;

@Service
public class EmployeePayrollService {

    private final List<EmployeePayrollData> employeePayrollList = new ArrayList<>();

    public EmployeePayrollData createEmployee(EmployeeDTO employeeDTO){

        EmployeePayrollData employee = new EmployeePayrollData(employeeDTO.getName(), employeeDTO.getSalary());
        employeePayrollList.add(employee);
        return employee;

    }

    public EmployeePayrollData updateEmployee(EmployeeDTO employeeDTO){
        return new EmployeePayrollData(employeeDTO.getName(), employeeDTO.getSalary());
    }

    public List<EmployeePayrollData> getAllEmployees(){
        return employeePayrollList;
    }
}
