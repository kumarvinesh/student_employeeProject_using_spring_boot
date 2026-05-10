package com.vk.project3.controller;

import com.vk.project3.dto.StudentReq;
import com.vk.project3.dto.StudentResponse;
import com.vk.project3.service.Std;
import com.vk.project3.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class StudentController {
    @Autowired
    private Std stud;


    @PostMapping("/add/student")
    public ResponseEntity<String> addStudent(@RequestBody StudentReq req){
     stud.addStudent(req);
        return ResponseEntity.ok("Student added successfully");
    }
    @GetMapping("view/students")
    public List<StudentResponse> viewAllStudents(){
        return stud.viewAllStudents();
    }

    @GetMapping("/show/{id}")
    public ResponseEntity<?> viewStudentById(@PathVariable int id){
        Optional<StudentResponse> std = stud.viewStudentById(id);

        if (std.isPresent()){
            return ResponseEntity.ok(std.get());
        }
        else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Student not found with id: " + id);
        }
    }
    @PutMapping("/update/student/{id}")
    public ResponseEntity<String> updateStudent(@PathVariable int id, @RequestBody StudentReq studentReq){
         stud.updateStudent(id, studentReq);
         return ResponseEntity.ok("student updated successfully");
    }
    @DeleteMapping("/delete/student/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable int id){
      stud.deleteStudent(id);
      return ResponseEntity.ok("Student deleted successfully");
    }



}
