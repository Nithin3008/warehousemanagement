package com.warehouse.warehousemanagement.dto;

import com.warehouse.warehousemanagement.enums.UserRoles;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserResponse {

    private Long userId;

    private String email;

    private String name;

    private UserRoles roles;

    private LocalDateTime createdAt;
}
