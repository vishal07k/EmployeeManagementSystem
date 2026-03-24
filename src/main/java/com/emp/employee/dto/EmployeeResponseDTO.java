package com.emp.employee.dto;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeResponseDTO {

    private String employeeId;
    private String name;
    private String email;
    private String department;
    private String role;
}