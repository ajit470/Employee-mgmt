package com.as.emp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.as.emp.entity.Employee;

public interface EmpployeeRepository extends JpaRepository<Employee, Long>
{

}
