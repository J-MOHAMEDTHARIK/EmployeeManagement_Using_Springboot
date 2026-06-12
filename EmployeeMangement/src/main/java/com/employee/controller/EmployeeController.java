package com.employee.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.employee.entity.EmployeeEntity;
import com.employee.service.EmployeeService;

@RestController
@RequestMapping("/employee")
public class EmployeeController {
	
	 @Autowired
	 private EmployeeService service;
	 
	 @GetMapping
	 public List<EmployeeEntity> getAllEmployee()
	 {
		 return service.getAllEmployee();
	 }
	 
	 @GetMapping("/{id}")
	 public EmployeeEntity getEmployee(@PathVariable Long id) 
	 {
	
		 return service.getEmployeeById(id);
	 }
	 
	 @PostMapping
	 public EmployeeEntity createEmployee(@RequestBody EmployeeEntity employee) 
	 {
		 return service.saveEmployee(employee);
		 
	 }
	 
	 @PutMapping("/{id}")
	 public EmployeeEntity updateEmployee(@PathVariable Long id,@RequestBody EmployeeEntity employee) 
	 {
	
		 return service.updateEmployee(id,employee);
	 }
	 
	  @DeleteMapping("/{id}")
	    public String deleteEmployee(@PathVariable Long id) {

	        service.deleteEmployee(id);

	        return "Employee Deleted Successfully";
	    }
	 
	 


}
