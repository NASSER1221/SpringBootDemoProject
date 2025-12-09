package com.example.MySQLIntegration.DTO;

import com.example.MySQLIntegration.Entity.Course;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@Data
@NoArgsConstructor
@Builder
public class CourseDTO {
    private Integer courseId;
    private String courseName;
    private Integer mark;
    private Integer instructorId;
    private InstructorDTO instructorDTO;

}


