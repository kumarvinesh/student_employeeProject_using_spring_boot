package com.vk.project3.dto;


import lombok.Data;

@Data
public class StudentReq {

    private String stdName;
    private int stdAge;
    private String stdEmail;
    private String stdPhone;
    private int  deptId;

}
