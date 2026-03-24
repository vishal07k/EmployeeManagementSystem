package com.emp.employee.service.impl;

import com.emp.employee.dto.*;
import com.emp.employee.entity.Employee;
import com.emp.employee.repository.EmployeeRepository;
import com.emp.employee.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository repository;

    private Logger logger = LoggerFactory.getLogger(EmployeeServiceImpl.class);

    @Override
    public EmployeeResponseDTO createEmployee(EmployeeRequestDTO dto) {
        logger.info("Creating employeeee...............");
        Employee employee = Employee.builder()
                .name(dto.getName())
                .email(dto.getEmail())
                .department(dto.getDepartment())
                .password(dto.getPassword())
                .role(dto.getRole())
                .build();

        Employee saved = repository.save(employee);

        return mapToResponse(saved);
    }

    @Override
    public Page<EmployeeResponseDTO> getAllEmployees(Pageable pageable) {
        return repository.findAll(pageable)
                .map(emp -> EmployeeResponseDTO.builder()
                        .employeeId(emp.getId().toString())
                        .name(emp.getName())
                        .email(emp.getEmail())
                        .department(emp.getDepartment())
                        .build());
    }

    @Override
    public EmployeeResponseDTO getEmployeeById(String employeeId) {
        return null;
    }

    private EmployeeResponseDTO mapToResponse(Employee emp) {
        return EmployeeResponseDTO.builder()
                .employeeId(emp.getId().toString())
                .name(emp.getName())
                .email(emp.getEmail())
                .department(emp.getDepartment())
                .role(emp.getRole().toString())
                .build();
    }
}