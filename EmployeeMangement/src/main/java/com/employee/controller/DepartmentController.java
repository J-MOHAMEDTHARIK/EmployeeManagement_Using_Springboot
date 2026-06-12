package com.employee.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.employee.entity.DepartmentEntity;
import com.employee.service.DepartmentService;

@RestController
@RequestMapping("/department")
public class DepartmentController {

    @Autowired
    private DepartmentService service;

    @PostMapping
    public DepartmentEntity saveDepartment(
            @RequestBody DepartmentEntity department) {

        return service.saveDepartment(department);
    }

    @GetMapping
    public List<DepartmentEntity> getAllDepartments() {

        return service.getAllDepartments();
    }
}