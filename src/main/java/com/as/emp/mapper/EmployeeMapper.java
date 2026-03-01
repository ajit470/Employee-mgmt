package com.as.emp.mapper;

import com.as.emp.dto.EmployeeDto;
import com.as.emp.entity.Employee;

public class EmployeeMapper 
{
  public static EmployeeDto mapToEmployeeDto(Employee employee)
  {
	  return new EmployeeDto(
			 employee.getId(), 
			  employee.getFirstname(),
			  employee.getLastname(),
			  employee.getEmail()
			  );
			  
  }
  
  public static Employee mapToEmployee(EmployeeDto employeeDto) {
	  return new Employee(
			  employeeDto.getId(),
			  employeeDto.getFirstname(),
			  employeeDto.getLastname(),
			  employeeDto.getEmail()
			  );
  }
}
