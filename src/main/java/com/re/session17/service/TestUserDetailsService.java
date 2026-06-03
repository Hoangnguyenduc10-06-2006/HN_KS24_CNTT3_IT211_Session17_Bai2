package com.re.session17.service;


import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TestUserDetailsService implements UserDetailsService {

    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {

        return User.builder()
                .username(username)
                .password("123456")
                .authorities(List.of())
                .build();
    }
}
