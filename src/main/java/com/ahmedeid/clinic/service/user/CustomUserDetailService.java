package com.ahmedeid.clinic.service.user;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

public interface CustomUserDetailService {

    UserDetails loadUserByUsername(String username) throws UsernameNotFoundException;
}