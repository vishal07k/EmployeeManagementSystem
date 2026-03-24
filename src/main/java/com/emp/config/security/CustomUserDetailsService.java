package com.emp.config.security;

import com.emp.employee.entity.Employee;
import com.emp.employee.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {
    private final EmployeeRepository repository;


    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Employee employee = repository.findByEmail(username).orElseThrow(
                ()-> new UsernameNotFoundException("User not found with this email"));
        return new User(employee.getEmail(),
                employee.getPassword(),
                List.of(new SimpleGrantedAuthority(
                        employee.getRole().name())));
    }
}
