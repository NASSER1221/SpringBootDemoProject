package com.example.MySQLIntegration.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


import java.time.LocalDate;
@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PhoneNumber {
    @Id @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;
    private String number;
    private String countryCode;
    private String inLandLine;
    private Boolean isActive;
    private LocalDate createdDate;
    private LocalDate updatedDate;

    @ManyToOne
    @JoinColumn(name = "student_id")
    Student student;

}
