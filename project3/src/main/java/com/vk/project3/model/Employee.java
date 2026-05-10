package com.vk.project3.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Entity
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int empId;

    private String empName;

    @Column(nullable = false)
    private int empAge;

    @Column(unique = true, nullable = false)
    private String empEmail;

    @Column(nullable = false)
    private String empDesignation;

    @Column(nullable = false)
    private double empSalary;

    @Column(nullable = false)
    private String empCity;

    @Column(unique = true, nullable = false)
    private String empPhone;

    @ManyToOne
    @JoinColumn(name = "department_id")
    private Department department;

}
