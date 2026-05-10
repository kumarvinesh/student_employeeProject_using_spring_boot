package com.vk.project3.service;

import com.vk.project3.dto.StudentReq;
import com.vk.project3.dto.StudentResponse;

import java.util.List;
import java.util.Optional;

public interface Std {
    void addStudent(StudentReq req);
    List<StudentResponse> viewAllStudents();
    Optional<StudentResponse> viewStudentById(int id);
    void updateStudent(int id, StudentReq req);
    void deleteStudent(int id);
}
