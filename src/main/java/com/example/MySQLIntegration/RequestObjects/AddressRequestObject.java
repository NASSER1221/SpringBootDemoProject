package com.example.MySQLIntegration.RequestObjects;

import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AddressRequestObject {
    private Integer id;
    private String houseNumber;
    private String streetNumber;
    private String city;
    private String postalCode;
}
