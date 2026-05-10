package com.vk.project3.service;

import com.vk.project3.dto.StudentReq;
import com.vk.project3.dto.StudentResponse;
import com.vk.project3.model.Department;
import com.vk.project3.model.Student;
import com.vk.project3.repo.DepartmentRepo;
import com.vk.project3.repo.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class StudentService  implements Std{
    @Autowired
    private StudentRepo studentRepo;
    @Autowired
    private DepartmentRepo departmentRepo;

   @Override
    public void addStudent(StudentReq req) {
        Student student = new Student();

        student.setStdName(req.getStdName());
        student.setStdAge(req.getStdAge());
        student.setStdEmail(req.getStdEmail());
        student.setStdPhone(req.getStdPhone());
        Department department = departmentRepo.findById(req.getDeptId()).orElseThrow(() -> new RuntimeException("Department not found"));
        student.setDepartment(department);
        studentRepo.save(student);
    }
@Override
    public List<StudentResponse> viewAllStudents() {
        List<Student> std = studentRepo.findAll();

        return std.stream()
                .map(s -> new StudentResponse(
                s.getStdId(),
                s.getStdName(),
                s.getStdAge()))
                .collect(Collectors.toList());
    }
@Override
    public Optional<StudentResponse> viewStudentById(int id) {
      Optional<Student> s = studentRepo.findById(id);

          return s.map(std ->
                  new StudentResponse(
                          std.getStdId(), std.getStdName(), std.getStdAge()));

    }
@Override
    public void updateStudent(int id, StudentReq studentReq) {
        Optional<Student> s = studentRepo.findById(id);

        if (s.isPresent()){
            Student std = s.get();
            std.setStdName(studentReq.getStdName());
            std.setStdAge(studentReq.getStdAge());
            std.setStdPhone(studentReq.getStdPhone());
            std.setStdEmail(studentReq.getStdEmail());
            studentRepo.save(std);
        }
        else{
            throw new RuntimeException("Student with ID " + id + " not found.");
        }
    }
    @Override
    public void deleteStudent(int id){
        Optional<Student> student = studentRepo.findById(id);

        if (student.isPresent()){
          studentRepo.deleteById(id);
        }
        else {
            throw new RuntimeException("Student with ID " + id + " not found.");
        }
    }
}