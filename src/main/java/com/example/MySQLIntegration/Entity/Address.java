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
public class Address {

@Id @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;
    private String houseNumber;
    private String streetNumber;
    private String city;
    private String postalCode;
    private Boolean isActive;
    private LocalDate createdDate;
    private LocalDate updatedDate;


    @OneToOne
    @JoinColumn(name = "student_id")
    Student student;

}
