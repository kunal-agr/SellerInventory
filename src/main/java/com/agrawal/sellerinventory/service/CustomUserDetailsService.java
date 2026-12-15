package com.agrawal.sellerinventory.service;

import com.agrawal.sellerinventory.entity.User;
import com.agrawal.sellerinventory.repositary.UserRepositary;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepositary userRepositary;

    public CustomUserDetailsService(UserRepositary userRepositary) {
        this.userRepositary = userRepositary;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Optional<User> user = userRepositary.findByUsername(username);
        if (user.isEmpty()) {
            throw new UsernameNotFoundException(username);
        }

        User foundUser = user.get();
        return new CustomUserDetails(foundUser);
    }
}
