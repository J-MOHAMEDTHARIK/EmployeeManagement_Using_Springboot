package com.employee.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.employee.entity.DepartmentEntity;
import com.employee.entity.EmployeeEntity;
import com.employee.repository.DepartmentRepository;

@Service
public class DepartmentServiceImpl implements DepartmentService {

    @Autowired
    private DepartmentRepository deptRepo;

    @Override
    public DepartmentEntity saveDepartment(DepartmentEntity department) {

        if (department.getEmployees() != null) {

            for (EmployeeEntity employee : department.getEmployees()) {

                employee.setDepartment(department);
            }
        }

        return deptRepo.save(department);
    }

    @Override
    public List<DepartmentEntity> getAllDepartments() {

        return deptRepo.findAll();
    }
}