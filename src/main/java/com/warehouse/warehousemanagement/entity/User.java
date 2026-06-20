package com.warehouse.warehousemanagement.entity;

import com.warehouse.warehousemanagement.enums.UserRoles;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
@Table(name= "user")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private String email;

    private String password;

    @Enumerated(EnumType.STRING)
    private UserRoles roles;

    @CreationTimestamp
    private LocalDateTime createdAt;
}
