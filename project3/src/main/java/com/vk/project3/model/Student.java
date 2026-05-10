package com.vk.project3.model;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.stereotype.Component;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Entity
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int stdId;

    private String stdName;
    @Column(nullable = false)
    private int stdAge;
    @Column(unique = true,nullable = false)
    private String stdEmail;
    @Column(unique = true,nullable = false)
    private String stdPhone;

    @ManyToOne
    @JoinColumn(name = "department_id")
    private Department department;
}
