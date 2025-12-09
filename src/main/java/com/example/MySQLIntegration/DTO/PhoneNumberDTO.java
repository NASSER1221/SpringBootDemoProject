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
public class PhoneNumberDTO {
    private Integer id;
    private String number;
    private String countryCode;
    private String inLandLine;
}
