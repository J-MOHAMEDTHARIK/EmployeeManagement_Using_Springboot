package com.employee.service;

import java.util.List;

import com.employee.entity.EmployeeEntity;


public interface EmployeeService 
{

	EmployeeEntity saveEmployee(EmployeeEntity employee);
	
	List<EmployeeEntity> getAllEmployee();
	
	EmployeeEntity getEmployeeById(Long id);
	
	 EmployeeEntity updateEmployee(Long id, EmployeeEntity employee);

	 void deleteEmployee(Long id);
	
	
}
