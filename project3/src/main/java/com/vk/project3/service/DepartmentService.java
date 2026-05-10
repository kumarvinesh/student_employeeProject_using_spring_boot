package com.vk.project3.service;

import com.vk.project3.dto.DepartmentReq;
import com.vk.project3.dto.DepartmentResponse;
import com.vk.project3.dto.EmployeeResponse;
import com.vk.project3.model.Department;
import com.vk.project3.repo.DepartmentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class DepartmentService implements Dept {

    @Autowired
    private DepartmentRepo departmentRepo;

    @Override
    public void addDepartment(DepartmentReq departmentReq) {

    Department department = new Department();
    department.setDeptName(departmentReq.getDeptName());
    departmentRepo.save(department);
    }



    @Override
    public List<DepartmentResponse> viewAllDepartments() {

        List<Department> departments = departmentRepo.findAll();

        return departments
                        .stream()
                        .map(dept -> new DepartmentResponse(dept.getDeptId(),dept.getDeptName(),dept.getEmp()
                        .stream()
                        .map(employee -> new EmployeeResponse(employee.getEmpId(), employee.getEmpName(),employee.getEmpDesignation()))
                        .toList()
                ))
                        .toList();

    }

    @Override
    public Optional<DepartmentResponse> viewDepartmentById(int id) {

        Optional<Department> department = departmentRepo.findById(id);
        return department
                .map(dept -> new DepartmentResponse(
                        dept.getDeptId(), dept.getDeptName(),dept.getEmp()
                .stream()
                .map(employee -> new EmployeeResponse(employee.getEmpId(),employee.getEmpName(), employee.getEmpDesignation()))
                .toList()));
    }
    @Override
    public void updateDepartment(int id, DepartmentReq departmentReq) {
        Optional<Department> department = departmentRepo.findById(id);

        if (department.isPresent()){
            Department dept = department.get();

            dept.setDeptName(departmentReq.getDeptName());
            departmentRepo.save(dept);
        }
        else{
            throw new RuntimeException("Department not found");
        }
    }

@Override
    public void deleteDepartment(int id) {
        Optional<Department> department = departmentRepo.findById(id);

        if (department.isPresent()){
            departmentRepo.deleteById(id);
        }
        else {
            throw new RuntimeException("Department not found");
        }
    }

}
