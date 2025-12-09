package com.example.MySQLIntegration.RequestObjects;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class DepartmentRequestObject {
    private Integer id;
    private String name;
    private Boolean isActive=Boolean.TRUE;
}
