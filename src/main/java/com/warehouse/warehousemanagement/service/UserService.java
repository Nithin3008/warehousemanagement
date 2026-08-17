package com.warehouse.warehousemanagement.service;

import com.warehouse.warehousemanagement.dto.UserRegistrationRequest;
import com.warehouse.warehousemanagement.dto.UserResponse;

public interface UserService {

    UserResponse createUser(UserRegistrationRequest userReq);

    UserResponse getUserDetails(Long userId);

    UserResponse updateUserDetails(UserRegistrationRequest userReq, Long userId);
}
