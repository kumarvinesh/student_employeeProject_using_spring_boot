package com.vk.project3.controller;

import com.vk.project3.dto.EmployeeReq;
import com.vk.project3.dto.EmployeeResponse;
import com.vk.project3.service.Emp;
import com.vk.project3.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class EmployeeController {

    @Autowired
    private Emp emp;

    @PostMapping("/add/employee")
    public ResponseEntity<?> addEmployee(@RequestBody EmployeeReq employeeReq){
        emp.addEmployee(employeeReq);
        return ResponseEntity.ok("Employee added successfully");
    }

    @GetMapping("/view/all/employees")
    public List<EmployeeResponse> viewAll(){
        return emp.viewAllEmployees();
    }

    @GetMapping("/view/employee/{id}")
    public ResponseEntity<?> viewEmployeeById(@PathVariable int id){
        Optional<EmployeeResponse> employee = emp.viewEmployeeById(id);

        if (employee.isPresent()){
            return ResponseEntity.ok(employee.get());
        }
        else{
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Department not found");
        }
    }

    @PutMapping("/update/employee/{id}")
    public ResponseEntity<?> updateEmployee(@PathVariable int id, @RequestBody EmployeeReq employeeReq){
        emp.updateEmployee(id, employeeReq);
        return ResponseEntity.ok("Employee updated successfully");

    }

    @DeleteMapping("/delete/employee/{id}")
    public ResponseEntity<?> deleteEmployee(@PathVariable int id){
        emp.deleteEmployee(id);
        return ResponseEntity.ok("Employee deleted successfully");
    }
}
