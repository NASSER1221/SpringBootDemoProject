package com.example.MySQLIntegration.RequestObjects;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@Data
@Builder
@NoArgsConstructor
public class CourseRequestObject {
    private String courseName;
    private Integer courseId;
    private Integer mark;
    private String courseCode;
    private Integer instructorId;
    private Boolean isActive=Boolean.TRUE;
}
