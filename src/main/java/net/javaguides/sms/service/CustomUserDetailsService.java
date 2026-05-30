package net.javaguides.sms.service;


import net.javaguides.sms.entity.User;
import net.javaguides.sms.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service

    public class CustomUserDetailsService implements UserDetailsService {

        @Autowired
        private UserRepository userRepository;

        @Override
        public UserDetails loadUserByUsername(String email) {

            User user = null;
            try {
                user = userRepository.findByEmail(email)
                        .orElseThrow(() -> new Exception("Email not found"));
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
//            if(user == null){
//                throw new UsernameNotFoundException("User not found");
//            }

            return org.springframework.security.core.userdetails.User
                    .builder()
                    .username(user.getEmail()) // login using email
                    .password(user.getPassword())
                    .roles(user.getRole())
                    .build();
        }
    }

