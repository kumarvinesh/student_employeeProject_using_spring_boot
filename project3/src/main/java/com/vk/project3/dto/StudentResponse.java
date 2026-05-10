package com.vk.project3.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class StudentResponse {
    private int id;
    private String name;
    private int age;
}
