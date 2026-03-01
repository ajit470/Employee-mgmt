package com.as.emp.service.impl;

import java.util.List;import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.as.emp.dto.EmployeeDto;
import com.as.emp.dto.exception.ResourceNotfoundException;
import com.as.emp.entity.Employee;
import com.as.emp.mapper.EmployeeMapper;
import com.as.emp.repository.EmpployeeRepository;
import com.as.emp.service.EmployeeService;

@Service
public class EmployeeServiceImpl implements EmployeeService
{
   @Autowired
	private EmpployeeRepository employeerepository;
	
	@Override
	public EmployeeDto createEmployee(EmployeeDto employeeDto) {
		Employee employee = EmployeeMapper.mapToEmployee(employeeDto);
		Employee savedEmployee = employeerepository.save(employee);
		
		return EmployeeMapper.mapToEmployeeDto(savedEmployee);
	}

	@Override
	public EmployeeDto getEmployeeById(Long employeeId) 
	{
		Employee employee = employeerepository.findById(employeeId)
		.orElseThrow(() -> new ResourceNotfoundException("Employee is not exist with given id : " + employeeId));
		return EmployeeMapper.mapToEmployeeDto(employee);
	}

	@Override
	public List<EmployeeDto> getAllEmplyee()
	{
		List<Employee> employees = employeerepository.findAll();
		return employees.stream().map((employee) -> EmployeeMapper.mapToEmployeeDto(employee))
				.collect(Collectors.toList());
	}

	@Override
	public EmployeeDto updateEmployee(Long employeeId, EmployeeDto updatedEmployee)
	{
		Employee employee = employeerepository.findById(employeeId).orElseThrow(() -> new ResourceNotfoundException("Employee is not exist with given Id : " + employeeId));
		employee.setFirstname(updatedEmployee.getFirstname());
		employee.setLastname(updatedEmployee.getLastname());
		employee.setEmail(updatedEmployee.getEmail());
		
		Employee updatedEmployeeObj = employeerepository.save(employee);
		return EmployeeMapper.mapToEmployeeDto(updatedEmployeeObj);
	}

	@Override
	public void deleteEmployee(long employeeId) 
	{
		Employee employee = employeerepository.findById(employeeId).orElseThrow(
				() -> new ResourceNotfoundException("Employee is not exist with given Id : " + employeeId));
		employeerepository.deleteById(employeeId);
		
		
	}

}
