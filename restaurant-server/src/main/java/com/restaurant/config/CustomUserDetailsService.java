package com.restaurant.config;

import com.restaurant.service.StaffService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import java.util.ArrayList;

@Component
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private StaffService staffService;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        com.restaurant.entity.Staff staff = staffService.getByUsername(username);
        if (staff == null) {
            throw new UsernameNotFoundException("用户不存在");
        }
        return new User(staff.getUsername(), staff.getPassword(), new ArrayList<>());
    }
}
