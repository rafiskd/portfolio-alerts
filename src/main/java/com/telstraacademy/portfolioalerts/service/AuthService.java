package com.telstraacademy.portfolioalerts.service;


import com.telstraacademy.portfolioalerts.dto.request.LoginRequest;
import com.telstraacademy.portfolioalerts.dto.request.RegisterRequest;
import com.telstraacademy.portfolioalerts.dto.response.AuthResponse;
import com.telstraacademy.portfolioalerts.entity.User;
import com.telstraacademy.portfolioalerts.repository.UserRepository;
import com.telstraacademy.portfolioalerts.security.JwtTokenProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder encoder;
    private final JwtTokenProvider jwt;

    public void register(RegisterRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(encoder.encode(request.getPassword()));

        userRepository.save(user);
    }

    public AuthResponse login(LoginRequest request) {

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!encoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        String token = jwt.generateToken(user.getEmail());
        return new AuthResponse(token);
    }
}

