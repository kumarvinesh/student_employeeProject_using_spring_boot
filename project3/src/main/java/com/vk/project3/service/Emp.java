package com.vk.project3.service;

import com.vk.project3.dto.EmployeeReq;
import com.vk.project3.dto.EmployeeResponse;

import java.util.List;
import java.util.Optional;

public interface Emp {
    void addEmployee(EmployeeReq employeeReq);
    List<EmployeeResponse> viewAllEmployees();
    Optional<EmployeeResponse> viewEmployeeById(int id);
    void updateEmployee(int id, EmployeeReq employeeReq);
    void deleteEmployee(int id);

}
