package com.vk.project3.dto;

import com.vk.project3.model.Department;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class EmployeeResponse {
    private int empId;
    private String empName;
    private String empDesignation;

}
