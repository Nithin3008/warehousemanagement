package com.warehouse.warehousemanagement.dto;

import com.warehouse.warehousemanagement.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserResponseMapper {

        @Mapping(target = "password", ignore = true)
        User toEntity(UserRegistrationRequest request);

        UserResponse toResponse(User user);
}
