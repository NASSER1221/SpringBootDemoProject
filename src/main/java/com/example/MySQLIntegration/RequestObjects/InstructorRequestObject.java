package com.example.MySQLIntegration.RequestObjects;



import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@Data
@Builder
@NoArgsConstructor
public class InstructorRequestObject {
    private Integer instructorId;
    private String name;
    private Integer age;
    private String address;
    private Integer departmentId;
    private Boolean isActive;

}
