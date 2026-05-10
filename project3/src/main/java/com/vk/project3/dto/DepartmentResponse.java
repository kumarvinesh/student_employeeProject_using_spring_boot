package com.vk.project3.dto;

import com.vk.project3.model.Employee;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class DepartmentResponse {
    private int deptId;
    private String deptName;
    private List<EmployeeResponse> employees;

}
