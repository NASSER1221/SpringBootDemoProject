package com.example.MySQLIntegration.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;


@AllArgsConstructor
@Data
@Entity
@Builder
public class Instructor {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;
    private String name;
    private Integer age;
    private String address;
    private Boolean isActive;
    @OneToOne(mappedBy = "instructor",cascade = CascadeType.ALL)
    Course course;

    @ManyToOne
    @JoinColumn(name = "department_id")
    Department department;

}
