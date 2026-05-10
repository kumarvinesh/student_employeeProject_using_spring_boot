package com.vk.project3.controller;

import com.vk.project3.Student1;
import com.vk.project3.dto.DepartmentReq;
import com.vk.project3.dto.DepartmentResponse;
import com.vk.project3.model.Department;
import com.vk.project3.service.DepartmentService;
import com.vk.project3.service.Dept;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class DepartmentController {

    @Autowired
    private Dept dept;

    @PostMapping("/add/department")
    public ResponseEntity<String> addDepartment(@RequestBody DepartmentReq departmentReq){
        dept.addDepartment(departmentReq);
        return ResponseEntity.ok("Department added successfully");
    }
    @GetMapping("/view/all/departments")
    public List<DepartmentResponse> viewAllDepartments(){
        return dept.viewAllDepartments();
    }
    @GetMapping("/view/department/{id}")
    public ResponseEntity<DepartmentResponse> viewDepartmentById(@PathVariable int id){
        return dept.viewDepartmentById(id).map(ResponseEntity::ok) .orElseGet(() -> ResponseEntity.notFound().build());


    }
    @PutMapping("/update/department/{id}")
    public ResponseEntity<?> updateDepartment(@PathVariable int id, @RequestBody DepartmentReq departmentReq){
       dept.updateDepartment(id, departmentReq);

        return ResponseEntity.ok("Department Updated successfully");
    }
    @DeleteMapping("/delete/department/{id}")
    public ResponseEntity<?> deleteDepartment(@PathVariable int id){
      dept.deleteDepartment(id);
      return ResponseEntity.ok("Department deleted successfully");
    }

}
