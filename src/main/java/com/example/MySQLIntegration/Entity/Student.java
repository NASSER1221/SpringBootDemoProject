package com.example.MySQLIntegration.Entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Entity
@Builder
@Data
public class Student {
    @Id @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;
    private String firstName;
    private String lastName;
    private String email;
    private LocalDate dateOfBirth;
    private String gender;
    private Boolean isActive;
    private LocalDate createdDate;
    private LocalDate updatedDate;

    @OneToMany(mappedBy = "student",cascade = CascadeType.ALL)
    List<PhoneNumber> phoneNumber;
    @OneToOne(mappedBy = "address",cascade = CascadeType.ALL)
    Address address;

}
