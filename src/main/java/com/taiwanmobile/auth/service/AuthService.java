package com.taiwanmobile.auth.service;

import com.taiwanmobile.auth.dto.AuthRequest;
import com.taiwanmobile.auth.exception.AuthException;
import com.taiwanmobile.auth.model.UserAccount;
import com.taiwanmobile.auth.repository.InMemoryUserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final InMemoryUserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(InMemoryUserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public void register(AuthRequest request) {
        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new AuthException("Email is already registered.");
        }

        String encryptedPassword = passwordEncoder.encode(request.getPassword());
        UserAccount account = new UserAccount(request.getEmail(), encryptedPassword);
        userRepository.save(account);
    }

    public void login(AuthRequest request) {
        UserAccount account = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new AuthException("Invalid email or password."));

        boolean isPasswordMatch = passwordEncoder.matches(request.getPassword(), account.getPasswordHash());
        if (!isPasswordMatch) {
            throw new AuthException("Invalid email or password.");
        }
    }
}
