package com.emp.employee.entity;

import jakarta.persistence.*;
import lombok.*;


@Entity
@Table(name = "employees", indexes = {
        @Index(name = "idx_email", columnList = "email", unique = true),
        @Index(name = "idx_employee_id", columnList = "employeeId", unique = true)
})
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    private String department;

    @Column(nullable = false)
    private String password;

    @Enumerated(EnumType.STRING)
    private Role role;
}
