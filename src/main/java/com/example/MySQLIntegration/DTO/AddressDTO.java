package com.example.MySQLIntegration.DTO;


import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AddressDTO {

    private Integer id;
    private String houseNumber;
    private String streetNumber;
    private String city;
    private String postalCode;

}
