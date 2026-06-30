package com.demo.codingshuttle.springboot_deployement_with_ci.cd.week_8.services;

import com.demo.codingshuttle.springboot_deployement_with_ci.cd.week_8.dto.EmployeeDto;

public interface EmployeeService {
    EmployeeDto getEmployeeById(Long id);


    EmployeeDto createNewEmployee(EmployeeDto employeeDto);
    EmployeeDto updateEmployee(Long id,EmployeeDto employeeDto);
    void deleteEmployee(Long id);
}
