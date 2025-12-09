package com.example.MySQLIntegration.ResponseObjects;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AddressResponseObject {

        private Integer id;
        private String houseNumber;
        private String streetNumber;
        private String city;
        private String postalCode;

}
