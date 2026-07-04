package com.example.dash.security;

import com.example.dash.exception.NotFoundException;
import com.example.dash.users.entity.User;
import com.example.dash.users.repo.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private UserRepository userRepository;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user=userRepository.findByEmail(username)
                .orElseThrow(() -> new NotFoundException("Email not found"));
        return AuthUser.builder()
                .user(user)
                .build();
    }
}
