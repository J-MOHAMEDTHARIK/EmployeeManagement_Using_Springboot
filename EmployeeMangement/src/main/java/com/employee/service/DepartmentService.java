package com.employee.service;

import java.util.List;

import com.employee.entity.DepartmentEntity;

public interface DepartmentService {

    DepartmentEntity saveDepartment(DepartmentEntity department);

    List<DepartmentEntity> getAllDepartments();
}