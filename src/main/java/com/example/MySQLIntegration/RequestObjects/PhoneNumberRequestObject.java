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
public class PhoneNumberRequestObject {
    private Integer id;
    private String number;
    private String countryCode;
    private String inLandLine;
    private Integer student_id;
}
