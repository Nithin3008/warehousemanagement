package com.warehouse.warehousemanagement.service.impl;

import com.warehouse.warehousemanagement.dto.UserRegistrationRequest;
import com.warehouse.warehousemanagement.dto.UserResponse;
import com.warehouse.warehousemanagement.dto.UserResponseMapper;
import com.warehouse.warehousemanagement.entity.User;
import com.warehouse.warehousemanagement.exception.DuplicateResourceException;
import com.warehouse.warehousemanagement.exception.ResourceNotFoundException;
import com.warehouse.warehousemanagement.repository.UserRepo;
import com.warehouse.warehousemanagement.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepo userRepo;
    private final UserResponseMapper userResponseMapper;
    private final PasswordEncoder passwordEncoder;

    @Override
    public UserResponse createUser(UserRegistrationRequest userReq) {
        if(userRepo.existsByEmail(userReq.getEmail()))
            throw new DuplicateResourceException("User Already Exists");
        User newUser = userResponseMapper.toEntity(userReq);
        newUser.setPassword(passwordEncoder.encode(userReq.getPassword()));
        return userResponseMapper.toResponse( userRepo.save(newUser));
    }

    @Override
    public UserResponse getUserDetails(Long userId) {
        User findUser = userRepo.findById(userId).orElseThrow(()->new ResourceNotFoundException("No User found"));
        return userResponseMapper.toResponse(findUser);
    }

    @Override
    public UserResponse updateUserDetails(UserRegistrationRequest userReq, Long userId) {
       User updateUser = userRepo.findById(userId).orElseThrow(()->new ResourceNotFoundException("No User found"));
        updateUser.setEmail(userReq.getEmail());
        updateUser.setName(userReq.getName());
        updateUser.setPassword(passwordEncoder.encode(userReq.getPassword()));
        return userResponseMapper.toResponse( userRepo.save(updateUser));
    }
}
