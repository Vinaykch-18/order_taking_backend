package com.example.ordertaking.services;

import com.example.ordertaking.dto.LoginRequest;
import com.example.ordertaking.dto.LoginResponse;
import com.example.ordertaking.entity.User;
import com.example.ordertaking.repositories.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepository;

    public AuthService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public LoginResponse login(LoginRequest request) {

        LoginResponse response = new LoginResponse();

        User user = userRepository.findByUsernameAndPassword(
                request.getUsername(),
                request.getPassword()
        );

        if (user != null) {
            response.setSuccess(true);
            response.setUserId(user.getId());
            response.setUsername(user.getUsername());
            response.setMessage("Login successful");
        } else {
            response.setSuccess(false);
            response.setMessage("Invalid credentials");
        }

        return response;
    }
}
