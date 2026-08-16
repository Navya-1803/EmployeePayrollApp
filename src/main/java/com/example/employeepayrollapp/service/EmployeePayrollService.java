package com.example.employeepayrollapp.service;

import com.example.employeepayrollapp.dto.EmployeeDTO;
import com.example.employeepayrollapp.model.EmployeePayrollData;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

@Service
public class EmployeePayrollService {

    public EmployeePayrollData createEmployee(EmployeeDTO employeeDTO){

        return new EmployeePayrollData(employeeDTO.getName(), employeeDTO.getSalary());

    }

    public EmployeePayrollData updateEmployee(EmployeeDTO employeeDTO){
        return new EmployeePayrollData(employeeDTO.getName(), employeeDTO.getSalary());
    }
}
