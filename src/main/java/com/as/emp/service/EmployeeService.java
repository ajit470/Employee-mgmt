package com.as.emp.service;

import java.util.List;

import com.as.emp.dto.EmployeeDto;

public interface EmployeeService 
{
  EmployeeDto createEmployee(EmployeeDto employeeDto);

  EmployeeDto getEmployeeById(Long employeeId);
  
  List<EmployeeDto> getAllEmplyee();

}
