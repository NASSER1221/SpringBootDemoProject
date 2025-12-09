package com.example.MySQLIntegration.ResponseObjects;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PhoneNumberResponseObject {

        private Integer id;
        private String number;
        private String countryCode;
        private String inLandLine;

}
