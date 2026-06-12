package com.employee.service;

import java.util.List;

import org.hibernate.sql.model.ast.builder.CollectionRowDeleteByUpdateSetNullBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.employee.entity.EmployeeEntity;
import com.employee.repository.EmployeeRepository;

@Service
public class EmployeeServiceImpl implements EmployeeService 
{
	@Autowired
	private EmployeeRepository empRepo;

	@Override
	public EmployeeEntity saveEmployee(EmployeeEntity employee) {
		
		return empRepo.save(employee);
	}

	@Override
	public List<EmployeeEntity> getAllEmployee() {
		
		return empRepo.findAll();
	}

	@Override
	public EmployeeEntity getEmployeeById(Long id) {
		
		return empRepo.findById(id).get();
	}

	@Override
	public EmployeeEntity updateEmployee(Long id, EmployeeEntity employee) {
		
		EmployeeEntity existing = empRepo.findById(id).orElse(null);
		
		if(existing != null) 
		{
		
			existing.setEmpName(employee.getEmpName());
			existing.setEmpDepartment(employee.getEmpDepartment());
			existing.setEmpEmail(employee.getEmpEmail());
			existing.setEmpSalary(employee.getEmpSalary());
			
			return empRepo.save(existing);
			
			
		}
		return null;
	}

	@Override
	public void deleteEmployee(Long id) 
	{
		
	 empRepo.deleteById(id);
	}



}
