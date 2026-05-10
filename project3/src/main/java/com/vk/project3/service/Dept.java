package com.vk.project3.service;

import com.vk.project3.dto.DepartmentReq;
import com.vk.project3.dto.DepartmentResponse;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

public interface Dept {

    void addDepartment(DepartmentReq departmentReq);
    List<DepartmentResponse> viewAllDepartments();
    Optional<DepartmentResponse> viewDepartmentById(int id);
    void updateDepartment(int id, DepartmentReq departmentReq);
    void deleteDepartment(int id);
}
