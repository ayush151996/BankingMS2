package com.banking.microservice.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.banking.microservice.entity.User;
import com.banking.microservice.jwt.JwtUtil;
import com.banking.microservice.repo.UserRepo;

@Service
public class AuthService {
    @Autowired UserRepo repo;
    @Autowired BCryptPasswordEncoder encoder;
    @Autowired JwtUtil jwt;
    @Autowired EmailService emailService;

    public User register(User u) {
    	repo.findById(u.getId()).ifPresent(x -> { throw new RuntimeException("Duplicate ID"); });
        repo.findByEmail(u.email).ifPresent(x -> { throw new RuntimeException("Duplicate EMail"); });
        u.password = encoder.encode(u.password);
        User savedUser = repo.save(u);
        emailService.send(
                savedUser.email,
                "Registration Successful",
                "Hello " + savedUser.name + ", your account has been created successfully with password " + savedUser.password+"Your ID is : "+ savedUser.getId());
          return savedUser;
    }

    public String login(Long id, String pass) {
        User u = repo.findById(id).orElseThrow();
        if (!encoder.matches(pass, u.password))throw new RuntimeException("Invalid");
        return jwt.generate(id);
    }
}