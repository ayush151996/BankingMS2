package com.banking.microservice.controllers;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.banking.microservice.entity.RefreshToken;
import com.banking.microservice.entity.User;
import com.banking.microservice.jwt.JwtUtil;
import com.banking.microservice.service.AuthService;
import com.banking.microservice.service.RefreshTokenService;

@RestController
@RequestMapping("/auth")
public class AuthController {
    @Autowired public AuthService s;
    @Autowired public RefreshTokenService refreshService;
    @Autowired public JwtUtil jwtUtil;

    @PostMapping("/register") 
    public User r(@RequestBody User u){
    	return s.register(u);
    	}    
    @PostMapping("/login") 
    public Map<String, String> l(@RequestBody User u){
    	String jwt = s.login(u.getId(),u.getPassword());
    	RefreshToken rt = refreshService.create(u.email);

    	    return Map.of(
                    "accessToken", jwt,
                    "refreshToken", rt.getToken()
            );
    } 
    @PostMapping("/refresh")
    public String refresh(@RequestParam String refreshToken) {
        String id = refreshService.validate(refreshToken);
        return jwtUtil.generate(Long.parseLong(id));
    }
}