package com.example.MySQLIntegration.ResponseObjects;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StudentResponseObject {

        private Integer id;
        private String firstName;
        private String lastName;
        private String email;
        private LocalDate dateOfBirth;
        private String gender;

}
