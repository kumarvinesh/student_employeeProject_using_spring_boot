package com.vk.project3.dto;

import jakarta.persistence.Column;
import lombok.Data;

@Data
public class EmployeeReq {

    private String empName;
    private int empAge;
    private String empDesignation;
    private String empCity;
    private String empEmail;
    private String empPhone;
    private double empSalary;
    private int deptId;
}
