package com.employee.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.employee.entity.DepartmentEntity;

public interface DepartmentRepository
        extends JpaRepository<DepartmentEntity, Long> {

}