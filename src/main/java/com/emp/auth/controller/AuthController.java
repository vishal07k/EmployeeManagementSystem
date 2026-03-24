package com.emp.auth.controller;

import com.emp.auth.dto.AuthRequest;
import com.emp.auth.dto.AuthResponse;
import com.emp.config.util.JwtUtil;
import com.emp.employee.dto.EmployeeRequestDTO;
import com.emp.employee.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationManager authManager;
    private final JwtUtil jwtUtil;
    private final EmployeeService employeeService;
    private final PasswordEncoder encoder;

    @PostMapping("/register")
    public String register(@RequestBody EmployeeRequestDTO employee) {

        employee.setPassword(encoder.encode(employee.getPassword()));

        employeeService.createEmployee(employee);

        return "User registered";
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody AuthRequest request) {

        Authentication auth = authManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );

        User user = (User) auth.getPrincipal();

        String token = jwtUtil.generateToken(user.getUsername(),
                user.getAuthorities().iterator().next().getAuthority());

        return new AuthResponse(token);
    }
}
