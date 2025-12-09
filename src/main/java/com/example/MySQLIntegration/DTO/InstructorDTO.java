package com.example.MySQLIntegration.DTO;

import com.example.MySQLIntegration.Entity.Instructor;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@Data
@NoArgsConstructor
@Builder
public class InstructorDTO {

    private Integer instructorId;
    private String name;
    private Integer age;
    private String address;
    private Integer departmentId;

}
