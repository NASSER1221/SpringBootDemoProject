package com.example.MySQLIntegration.ResponseObjects;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@Data
@Builder
@NoArgsConstructor
public class CourseResponseObject {
    private String courseName;
    private String courseCode;
}
