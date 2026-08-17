package com.warehouse.warehousemanagement.security;

import com.warehouse.warehousemanagement.entity.User;
import com.warehouse.warehousemanagement.repository.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;


//this class is created to fetch the data from db since spring security does not have access to the db.
@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepo userRepo;

    @Override
    public CustomUser loadUserByUsername(String email) throws UsernameNotFoundException {
        User user = userRepo.findByEmail(email).orElseThrow(()-> new UsernameNotFoundException("No user found"));
        return new CustomUser(user);
    }
}
