package com.example.MySQLIntegration.Entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@AllArgsConstructor
@Data
@Entity
@Builder
public class Course {

    private String courseName;
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer courseId;
    private Integer mark;
    private String courseCode;
    private Boolean isActive;
    @OneToOne @JoinColumn(name = "instructor_id")
    Instructor instructor;

}
