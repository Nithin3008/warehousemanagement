package com.warehouse.warehousemanagement.controller;

import com.warehouse.warehousemanagement.dto.AuthResponseDto;
import com.warehouse.warehousemanagement.dto.LoginRequestDto;
import com.warehouse.warehousemanagement.dto.UserRegistrationRequest;
import com.warehouse.warehousemanagement.dto.UserResponse;
import com.warehouse.warehousemanagement.exception.InvalidOperationException;
import com.warehouse.warehousemanagement.security.CustomUserDetailsService;
import com.warehouse.warehousemanagement.security.JwtUtils;
import com.warehouse.warehousemanagement.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    private final CustomUserDetailsService customUserDetailsService;
    private final JwtUtils jwtUtils;
    private final PasswordEncoder passwordEncoder;
    private final UserService userService;

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDto> LoginUser(@Valid @RequestBody  LoginRequestDto loginRequest) {
        UserDetails details = customUserDetailsService.loadUserByUsername(loginRequest.getEmail());
        if (passwordEncoder.matches(loginRequest.getPassword(),details.getPassword())){
            String token = jwtUtils.generateToken(details.getUsername());
            return ResponseEntity.status(HttpStatus.ACCEPTED).body(new AuthResponseDto(token));
        }
        else
             throw new InvalidOperationException("Please check you login details");
    }

    @PostMapping("/register")
    public ResponseEntity<AuthResponseDto>SignupUser(@Valid @RequestBody  UserRegistrationRequest newUser){
        UserResponse createdUser = userService.createUser(newUser);
        String token = jwtUtils.generateToken(createdUser.getEmail());
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(new AuthResponseDto(token));
    }



}
