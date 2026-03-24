package com.emp.employee.controller;

import com.emp.employee.dto.EmployeeRequestDTO;
import com.emp.employee.dto.EmployeeResponseDTO;
import com.emp.employee.service.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/employees")
@RequiredArgsConstructor
public class EmployeeController {

    private Logger logger = LoggerFactory.getLogger(EmployeeController.class);
    private final EmployeeService service;

    @PostMapping
    public ResponseEntity<EmployeeResponseDTO> create(
            @Valid @RequestBody EmployeeRequestDTO dto) {
        logger.info("Create Emp API hited ......");
        return ResponseEntity.ok(service.createEmployee(dto));
    }

    @GetMapping
    public ResponseEntity<Page<EmployeeResponseDTO>> getAll(Pageable pageable) {
        logger.info("Get EMP API hitting .................");
        return ResponseEntity.ok(service.getAllEmployees(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmployeeResponseDTO> getById(@PathVariable String id) {
        return ResponseEntity.ok(service.getEmployeeById(id));
    }
}
